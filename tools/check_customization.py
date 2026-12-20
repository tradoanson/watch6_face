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
    assert face.find(".//"+tag).get("tintColor")=="[CONFIGURATION.hand_color]"
assert len(list(face.iter("ComplicationSlot")))==8
print("Native color options, localization and slot preservation PASS")
