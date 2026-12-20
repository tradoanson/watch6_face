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
preview=Image.new('RGB',(450,450),'black')
preview.paste(dial,(0,0),dial)
d=ImageDraw.Draw(preview)
d.text((190,50),'TRA SON',fill='white')
d.text((200,140),'07:48',fill='white')
d.line((225,255,185,270),fill='white',width=8)
d.line((225,255,225,195),fill='white',width=4)
preview.save(out/'preview.png')
