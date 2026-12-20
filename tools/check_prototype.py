from pathlib import Path
import xml.etree.ElementTree as ET
root = Path(__file__).resolve().parents[1]
main = root / 'face/src/main'
manifest = ET.parse(main / 'AndroidManifest.xml').getroot()
ns = '{http://schemas.android.com/apk/res/android}'
assert manifest.find('application').get(ns+'hasCode') == 'false'
for p in (main/'res').rglob('*.xml'):
    ET.parse(p)
face = ET.parse(main/'res/raw/watchface.xml').getroot()
assert face.tag == 'WatchFace'
assert face.find('Scene/DigitalClock') is not None
assert face.find('Scene//AnalogClock') is not None
slots = [s.get('slotId') for s in face.iter('ComplicationSlot')]
assert len(slots) == len(set(slots)) == 8
for name in ('dial','hour','minute','preview'):
    assert (main/'res/drawable'/f'{name}.png').is_file()
print('Prototype structure PASS; not WFF schema validation')
