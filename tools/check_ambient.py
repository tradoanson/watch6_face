from pathlib import Path
import xml.etree.ElementTree as ET
scene=ET.parse(Path(__file__).resolve().parents[1]/'face/src/main/res/raw/watchface.xml').getroot().find('Scene')
assert scene.get('backgroundColor')=='#000000'
visible=[]
for part in scene:
    variant=part.find("Variant[@mode='AMBIENT'][@target='alpha']")
    assert variant is not None, part.tag
    if float(variant.get('value'))>0: visible.append(part)
assert len(visible)==1 and visible[0].tag=='DigitalClock'
clock=visible[0]
assert clock.get('alpha')=='0'
time=clock.find('TimeText')
assert time.get('format')=='hh:mm'
font=time.find('Font')
assert int(font.get('size'))<=48 and font.get('color')=='#999999'
print('Ambient isolation and minute-only display PASS; not measured power')
