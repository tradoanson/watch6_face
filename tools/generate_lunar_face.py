from pathlib import Path
from datetime import date, timedelta
import sys
import xml.etree.ElementTree as ET
p=Path(__file__).resolve().parents[1]/'face/src/main/res/raw/watchface.xml'
rows=[]
for line in Path(sys.argv[1]).read_text().splitlines():
    d,day,month,leap=line.split('\t')
    rows.append((date.fromisoformat(d),int(day),int(month),leap=='true'))
assert len(rows)==(date(2031,1,1)-date(2026,1,1)).days
assert all(d==date(2026,1,1)+timedelta(days=i) for i,(d,*_) in enumerate(rows))
segments=[]
for d,day,month,leap in rows:
    key=(d.year,d.month,day-d.day,month,leap)
    if segments and segments[-1][0]==key:
        segments[-1][2]=d.day
    else:
        segments.append([key,d.day,d.day])
assert len(segments)<150
# Exhaustively verify every generated segment against the astronomical reference.
for d,day,month,leap in rows:
    matches=[k for k,a,b in segments if k[:2]==(d.year,d.month) and a<=d.day<=b]
    assert len(matches)==1 and (d.day+matches[0][2],matches[0][3],matches[0][4])==(day,month,leap)
tree=ET.parse(p)
slot=tree.find(".//ComplicationSlot[@slotId='5']")
empty=slot.find("Complication[@type='EMPTY']")
for child in list(empty): empty.remove(child)
cond=ET.SubElement(empty,'Condition')
exprs=ET.SubElement(cond,'Expressions')
def part(parent,fmt=None,offset=0):
    t=ET.SubElement(parent,'PartText',x='0',y='0',width='140',height='35')
    f=ET.SubElement(ET.SubElement(t,'Text',align='CENTER'),'Font',family='SYNC_TO_DEVICE',size='22',color='#FFFFFF')
    if fmt is None: f.text='—'
    else:
        template=ET.SubElement(f,'Template')
        template.text=fmt
        ET.SubElement(template,'Parameter',expression=f'[DAY_OF_MONTH] + ({offset})')
for i,((y,m,offset,lm,leap),a,b) in enumerate(segments):
    name=f'lunar_{i}'
    ET.SubElement(exprs,'Expression',name=name).text=f'[YEAR] == {y} && [MONTH] == {m} && [DAY_OF_MONTH] >= {a} && [DAY_OF_MONTH] <= {b}'
    part(ET.SubElement(cond,'Compare',expression=name),f'%02d/{lm:02d}'+(' N' if leap else ''),offset)
part(ET.SubElement(cond,'Default'))
ET.indent(tree)
tree.write(p,encoding='unicode')
print(f'Native lunar table: {len(rows)} dates, {len(segments)} segments; exhaustive reference parity PASS')
