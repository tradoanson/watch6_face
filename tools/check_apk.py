import sys, zipfile
with zipfile.ZipFile(sys.argv[1]) as z:
    assert z.testzip() is None
    names = set(z.namelist())
    assert {'AndroidManifest.xml','resources.arsc','res/raw/watchface.xml'} <= names
    assert not any(n.endswith('.dex') or n.startswith('lib/') for n in names)
print('Resource-only APK integrity PASS')
