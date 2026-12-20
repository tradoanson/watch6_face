from PIL import Image, ImageDraw
from pathlib import Path
from math import sin, cos, pi
out=Path(__file__).resolve().parents[1]/'face/src/main/res/drawable'
out.mkdir(parents=True,exist_ok=True)
dial=Image.new('RGBA',(450,450))
d=ImageDraw.Draw(dial)
for i in range(60):
    a=i*pi/30
    r=201 if i%5==0 else 211
    d.line((225+216*sin(a),225-216*cos(a),225+r*sin(a),225-r*cos(a)),fill='white',width=3 if i%5==0 else 1)
# Inner analog dial shares the exact hand pivot (225, 255).
for i in range(12):
    a=i*pi/6
    d.line((225+72*sin(a),255-72*cos(a),225+65*sin(a),255-65*cos(a)),fill='white',width=2)
d.ellipse((222,252,228,258),fill='white')
dial.save(out/'dial.png')
for name,w,h in [('hour',12,65),('minute',6,94)]:
    im=Image.new('RGBA',(w,h))
    ImageDraw.Draw(im).rounded_rectangle((0,0,w-1,h-1),radius=w//2,fill='white')
    im.save(out/(name+'.png'))
for name,w,h in [('hour',12,65),('minute',6,94)]:
    im=Image.new('RGBA',(w,h))
    ImageDraw.Draw(im).polygon([(w//2,0),(w-1,h//3),(w-1,h-1),(0,h-1),(0,h//3)],fill='white')
    im.save(out/(name+'_pointed.png'))
# Static sample preview; never used as live complication data.
from PIL import ImageFont
import xml.etree.ElementTree as ET
preview=Image.new('RGB',(450,450),'black')
preview.paste(dial,(0,0),dial)
d=ImageDraw.Draw(preview)
scene=ET.parse(out.parent/'raw/watchface.xml').getroot().find('Scene')
def centered(node, value, size):
    x,y,w,h=(int(node.get(k)) for k in ('x','y','width','height'))
    d.text((x+w/2,y+h/2),value,font=ImageFont.truetype("DejaVuSans.ttf",size),fill='white',anchor='mm')
for node in scene.findall('PartText'):
    font=node.find('Text/Font')
    value=font.text if font.find('Template') is None else ('Chủ nhật' if node.get('y')=='61' else '20/12/2026')
    centered(node,value.strip(),int(font.get('size')))
centered(scene.find('DigitalClock'),'10:08',64)
for angle,length,width in [(304,53,12),(48,71,6)]:
    a=angle*pi/180
    d.line((225,255,225+length*sin(a),255-length*cos(a)),fill='white',width=width)
d.ellipse((221,251,229,259),fill='white')
samples=['76','4520','72%','85%','12/11','28°','09:00','Maps']
for node,value in zip(scene.findall('ComplicationSlot'),samples):
    centered(node,value,int(node.find("Complication[@type='SHORT_TEXT']/PartText/Text/Font").get('size')))
preview.save(out/'preview.png')
