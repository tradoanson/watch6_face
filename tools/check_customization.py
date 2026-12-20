import xml.etree.ElementTree as ET
from pathlib import Path
root=Path("face/src/main/res")
face=ET.parse(root/"raw/watchface.xml").getroot()
cfg=face.find("UserConfigurations/ColorConfiguration")
assert cfg.get("id")=="hand_color"
assert cfg.get("defaultValue")=="white"
options=cfg.findall("ColorOption")
assert len(options)==3
assert options[0].get("colors")=="#FFFFFFFF"
for folder in ("values","values-vi"):
    names={n.get("name") for n in ET.parse(root/folder/"strings.xml").getroot()}
    assert cfg.get("displayName") in names
    assert all(n.get("displayName") in names for n in options)
for tag in ("HourHand","MinuteHand"):
    hands=face.findall(".//"+tag)
    assert len(hands)==2
    assert all(h.get("tintColor")=="[CONFIGURATION.hand_color]" for h in hands)
assert len(list(face.iter("ComplicationSlot")))==8
print("Native color options, localization and slot preservation PASS")

style=face.find("UserConfigurations/ListConfiguration")
assert style.get("defaultValue")=="0"
group=face.find("Scene/Group")
assert group.find("Variant[@mode='AMBIENT']").get("value")=="0"
options=group.findall("ListConfiguration/ListOption")
assert [o.get("id") for o in options]==["0","1"]
for o in options:
    for h in o.findall("AnalogClock/HourHand")+o.findall("AnalogClock/MinuteHand"):
        assert (root/"drawable"/(h.get("resource")+".png")).is_file()
for folder in ("values","values-vi"):
    names={n.get("name") for n in ET.parse(root/folder/"strings.xml").getroot()}
    assert style.get("displayName") in names
    assert all(n.get("displayName") in names for n in style)
print("Both hand styles and ambient isolation PASS")

assert group.get("name")=="hand_style_group"
