from pathlib import Path
import xml.etree.ElementTree as ET
root = Path("face/src/main/res")
info = ET.parse(root / "xml/watch_face_info.xml").getroot()
assert info.tag == "WatchFaceInfo"
assert info.find("Editable").get("value") == "true"
assert info.find("Preview").get("value") == "@drawable/preview"
assert any(root.glob("drawable*/preview.*")), "Missing preview resource"
face = ET.parse(root / "raw/watchface.xml").getroot()
assert len(list(face.iter("ComplicationSlot"))) == 8
print("Standard picker metadata and eight slots PASS; Samsung device acceptance pending")
