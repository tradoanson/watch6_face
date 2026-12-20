from pathlib import Path
import xml.etree.ElementTree as ET
from math import hypot
root=ET.parse(Path(__file__).resolve().parents[1]/'face/src/main/res/raw/watchface.xml').getroot()
scene=root.find('Scene')
clocks=scene.findall('.//AnalogClock')
assert len(clocks)==2
for hand in [h for clock in clocks for h in clock]:
    if hand.tag not in ('HourHand','MinuteHand'): continue
    px=float(hand.get('x'))+float(hand.get('width'))*float(hand.get('pivotX'))
    py=float(hand.get('y'))+float(hand.get('height'))*float(hand.get('pivotY'))
    assert hypot(px-75,py-75)<0.01, (hand.tag,px,py)
for slot in scene.findall('ComplicationSlot'):
    x,y,w,h=[float(slot.get(k)) for k in ('x','y','width','height')]
    assert 0<=x and 0<=y and x+w<=450 and y+h<=450
    assert hypot(x+w/2-225,y+h/2-225)<210
    assert slot.find("Complication[@type='EMPTY']") is not None
print('Hand pivot, slot bounds and empty states PASS')

# All visible slot corners must remain inside the circular screen.
for slot in scene.findall('ComplicationSlot'):
    x,y,w,h=[float(slot.get(k)) for k in ('x','y','width','height')]
    assert all(hypot(a-225,b-225)<=220 for a in (x,x+w) for b in (y,y+h)), slot.get('slotId')
date=scene.find("PartText[@y='85']/Text/Font/Template")
assert date.text.strip()=='%02d/%02d/%04d'
assert [p.get('expression') for p in date.findall('Parameter')]==['[DAY_OF_MONTH]','[MONTH]','[YEAR]']
print('Circular slot bounds and separate date parameters PASS')

for slot_id in ('6','8'):
    slot=scene.find(f"ComplicationSlot[@slotId='{slot_id}']")
    assert set(slot.get('supportedTypes').split())=={'SHORT_TEXT','MONOCHROMATIC_IMAGE','EMPTY'}
    part=slot.find("Complication[@type='MONOCHROMATIC_IMAGE']/PartImage")
    assert part.find('Image').get('resource')=='[COMPLICATION.MONOCHROMATIC_IMAGE]'
    assert int(part.get('x'))+int(part.get('width'))<=int(slot.get('width'))
    assert int(part.get('y'))+int(part.get('height'))<=int(slot.get('height'))
print('Weather and shortcut icon compatibility PASS')
