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
