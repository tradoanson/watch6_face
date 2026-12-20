import sys, zipfile
with zipfile.ZipFile(sys.argv[1]) as src, zipfile.ZipFile(sys.argv[2], 'w') as dst:
    for item in src.infolist():
        n = item.filename
        if n.endswith('.dex') or n.startswith('lib/'):
            print('Removing executable entry:', n)
            continue
        if n.startswith('META-INF/') and n.upper().endswith(('.SF','.RSA','.DSA','.EC','MANIFEST.MF')):
            continue
        dst.writestr(item, src.read(item))
