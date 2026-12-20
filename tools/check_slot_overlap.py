import xml.etree.ElementTree as ET
from itertools import combinations
scene=ET.parse("face/src/main/res/raw/watchface.xml").getroot().find("Scene")
nodes=scene.findall("ComplicationSlot")+[n for n in scene.findall("PartText") if int(n.get("y"))>=190]
for a,b in combinations(nodes,2):
    x,y,w,h=[int(a.get(k)) for k in ("x","y","width","height")]
    X,Y,W,H=[int(b.get(k)) for k in ("x","y","width","height")]
    assert not (max(x,X)<min(x+w,X+W) and max(y,Y)<min(y+h,Y+H)), (a.attrib,b.attrib)
print("Data label and slot rectangles do not overlap")
