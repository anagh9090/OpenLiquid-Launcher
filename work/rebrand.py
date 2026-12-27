import os, re, shutil

ROOT = "/home/anagh/Projects/iOSLaucnherAnagh/work/apktool_out"
MANIFEST = os.path.join(ROOT, "AndroidManifest.xml")

s = open(MANIFEST, encoding="utf-8").read()

# manifest package / applicationId
s = s.replace('package="com.luutinhit.launcherios"', 'package="com.anagh.openliquid"')

# permissions (custom permission declarations and uses-permission)
s = s.replace('com.luutinhit.launcherios.permission.', 'com.anagh.openliquid.permission.')

# dynamic receiver permission
s = s.replace('com.luutinhit.launcherios.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION',
              'com.anagh.openliquid.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION')

# task affinities
s = s.replace('taskAffinity="com.luutinhit.launcherios.main"', 'taskAffinity="com.anagh.openliquid.main"')

# provider authorities
s = s.replace('android:authorities="com.luutinhit.launcherios.settings"',
              'android:authorities="com.anagh.openliquid.settings"')
s = s.replace('android:authorities="com.luutinhit.launcherios.mobileadsinitprovider"',
              'android:authorities="com.anagh.openliquid.mobileadsinitprovider"')
s = s.replace('android:authorities="com.luutinhit.launcherios.androidx-startup"',
              'android:authorities="com.anagh.openliquid.androidx-startup"')

# component class names: launcherios -> openliquid
def repl_launcherios(m):
    return m.group(0).replace('com.luutinhit.launcherios', 'com.anagh.openliquid')
s = re.sub(r'com\.luutinhit\.launcherios\.[A-Za-z0-9_$.]+', repl_launcherios, s)

# component class names: launcher6 -> openliquid.internal
def repl_launcher6(m):
    return m.group(0).replace('com.luutinhit.launcher6', 'com.anagh.openliquid.internal')
s = re.sub(r'com\.luutinhit\.launcher6\.[A-Za-z0-9_$.]+', repl_launcher6, s)

open(MANIFEST, "w", encoding="utf-8").write(s)
print("manifest done")

# resources: brand strings everywhere
for dirpath, dirnames, filenames in os.walk(os.path.join(ROOT, "res")):
    for fn in filenames:
        p = os.path.join(dirpath, fn)
        try:
            data = open(p, encoding="utf-8").read()
        except Exception:
            continue
        nd = data.replace("Glass Launcher", "OpenLiquid Launcher")
        if nd != data:
            open(p, "w", encoding="utf-8").write(nd)
            print("res:", p)

print("resources done")

# smali: rename package prefixes in all text
SMALI_DIRS = [d for d in os.listdir(ROOT) if d.startswith("smali")]
for sd in SMALI_DIRS:
    base = os.path.join(ROOT, sd)
    for dirpath, dirnames, filenames in os.walk(base):
        for fn in filenames:
            if not fn.endswith(".smali"):
                continue
            p = os.path.join(dirpath, fn)
            data = open(p, encoding="utf-8", errors="replace").read()
            nd = data
            # dotted forms
            nd = nd.replace("com.luutinhit.launcherios", "com.anagh.openliquid")
            nd = nd.replace("com.luutinhit.launcher6", "com.anagh.openliquid.internal")
            # slashed forms (descriptors / paths)
            nd = nd.replace("com/luutinhit/launcherios", "com/anagh/openliquid")
            nd = nd.replace("com/luutinhit/launcher6", "com/anagh/openliquid/internal")
            if nd != data:
                open(p, "w", encoding="utf-8").write(nd)

print("smali text done")

# rename smali directory trees
renames = [
    ("com/luutinhit/launcherios", "com/anagh/openliquid"),
    ("com/luutinhit/launcher6", "com/anagh/openliquid/internal"),
]
for sd in SMALI_DIRS:
    base = os.path.join(ROOT, sd)
    for old, new in renames:
        op = os.path.join(base, old)
        np = os.path.join(base, new)
        if os.path.exists(op):
            shutil.move(op, np)
            print("moved", op, "->", np)

print("ALL DONE")
