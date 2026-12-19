import os, re, subprocess, sys
from collections import defaultdict

root = r"C:\Users\diema\source\repos\xupertv\java-project"
our_classes_dir = os.path.join(root, "app", "build", "intermediates", "javac", "debug", "compileDebugJavaWithJavac", "classes")
orig_jar = os.path.join(root, "app", "libs", "xupertv-classes.jar")
JAVAP = r"C:\Users\diema\tools\jdk21\bin\javap.exe"

our = []
for dp, dn, fn in os.walk(our_classes_dir):
    for f in fn:
        if f.endswith(".class"):
            rel = os.path.relpath(os.path.join(dp, f), our_classes_dir)[:-6].replace("\\", ".")
            our.append(rel)
print("our classes", len(our))

def javap(classes, cp):
    res = {}
    B = 60
    for i in range(0, len(classes), B):
        batch = classes[i:i+B]
        r = subprocess.run([JAVAP, "-p", "-s", "-classpath", cp] + batch, capture_output=True, text=True, encoding="utf-8", errors="replace")
        cur = None
        pending = None
        for line in r.stdout.splitlines():
            m = re.match(r'^(?:public |protected |private |static |final |abstract |native |synchronized |transient |volatile |strictfp |default |sealed |non-sealed )*(class|interface|enum|@interface) ([\w.$]+)', line)
            if m and not line.startswith(" "):
                cur = m.group(2).replace("$", "$")
                res.setdefault(cur, {"header": line.strip(), "members": set()})
                pending = None
                continue
            if cur is None:
                continue
            if (re.match(r'^\s+(?:public |protected |private |static |final |abstract |native |synchronized |transient |volatile |strictfp |default )*[\w.$<>\[\], ?]+ [\w$<>]+\(', line)
                    or re.match(r'^\s+(?:public |protected |private |static |final |abstract |native |synchronized |transient |volatile |strictfp |default )*[\w.$]+\(', line)
                    or re.match(r'^\s+(?:public |protected |private |static |final |volatile |transient )*[\w.$<>\[\], ?]+ [\w$]+;', line)) and "{}" not in line:
                pending = line.strip()
                continue
            if "descriptor:" in line and pending is not None:
                desc = line.strip().split("descriptor: ")[1]
                res[cur]["members"].add((pending, desc))
                pending = None
    return res

ours = javap(our, our_classes_dir)
orig_names = [n for n in ours if n]
orig = javap(orig_names, orig_jar)

mismatch = []
missing = []
for name in sorted(ours):
    if re.search(r'\.R(\$|$)', name):
        continue
    if name not in orig:
        missing.append(name)
        continue
    o = ours[name]; g = orig[name]
    # compare non-private members
    def visible(members):
        out = set()
        for decl, desc in members:
            if "private " in decl:
                continue
            # normalize access order: keep only name+desc
            out.add((decl.split()[-1], desc))
        return out
    ov = visible(o["members"]); gv = visible(g["members"])
    if ov != gv:
        mismatch.append((name, sorted(ov - gv)[:3], sorted(gv - ov)[:3]))

print("missing in original:", len(missing), missing[:5])
print("API mismatches:", len(mismatch))
for n, extra, lost in mismatch[:30]:
    print(" ", n, "ours-only:", extra, "orig-only:", lost)
with open(r"C:\Users\diema\AppData\Local\Temp\opencode\api-mismatch.txt", "w", encoding="utf-8") as fh:
    for n, extra, lost in mismatch:
        fh.write(f"{n}\tours-only={extra}\torig-only={lost}\n")
