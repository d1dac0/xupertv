import os, re, shutil, subprocess
from collections import defaultdict

VF = r"C:\Users\diema\AppData\Local\Temp\opencode\vf-work2"
root = r"C:\Users\diema\source\repos\xupertv\java-project"
aj = r"C:\Users\diema\tools\android-sdk\platforms\android-36\android.jar"
rjar = os.path.join(root, "app", "build", "intermediates", "compile_and_runtime_not_namespaced_r_class_jar", "debug", "processDebugResources", "R.jar")
jar = os.path.join(root, "app", "libs", "xupertv-classes.jar")
out = r"C:\Users\diema\AppData\Local\Temp\opencode\fam-out"
argfn = r"C:\Users\diema\AppData\Local\Temp\opencode\fam-args.txt"
log = r"C:\Users\diema\AppData\Local\Temp\opencode\fam.log"
app_pkgs = ["adimage", "advertlib", "bigbee", "brasiltv", "component", "core", "dcs", "download", "interactive", "ixuea", "live", "login", "main", "mine", "mobile", "module", "open", "push", "request", "swlauthnew", "titan", "titans", "utils", "uyumao", "vod", "widget", "youth", "lzy", "therouter"]

all_files = []
for p in app_pkgs:
    base = os.path.join(VF, "com", p)
    if os.path.isdir(base):
        for dp, dn, fn in os.walk(base):
            for f in fn:
                if f.endswith(".java"):
                    all_files.append(os.path.join(dp, f).replace("\\", "/"))

def family(path):
    rel = os.path.relpath(path, VF).replace("\\", "/")
    d, f = os.path.split(rel)
    return d + "/" + f.split("$")[0]

fam = defaultdict(list)
for f in all_files:
    fam[family(f)].append(f)
print("families", len(fam), "files", len(all_files))

active = set(fam)
os.makedirs(out, exist_ok=True)

JDK = r"C:\Users\diema\tools\jdk17\bin\javac.exe"

for it in range(40):
    files = sorted(f for k in active for f in fam[k])
    args = ["-proc:none", "-source", "8", "-target", "8", "-encoding", "UTF-8", "-Xmaxerrs", "100000", "-Xlint:none",
            "-cp", ";".join([aj, jar, rjar]).replace("\\", "/"), "-d", out.replace("\\", "/")] + files
    with open(argfn, "w", encoding="utf-8") as fh:
        fh.write("\n".join('"' + a + '"' for a in args) + "\n")
    r = subprocess.run([JDK, "@" + argfn], capture_output=True, text=True, encoding="utf-8", errors="replace", cwd=root)
    err = r.stderr
    with open(log, "w", encoding="utf-8") as fh:
        fh.write(err)
    errs = re.findall(r'^(.+?\.java):(\d+): error: (.*)$', err, re.M)
    npe = "NullPointerException" in err
    print(f"iter {it}: families {len(active)} files {len(files)} errors {len(errs)} npe {npe} exit {r.returncode}")
    if not errs and not npe:
        print("SUCCESS")
        break
    bad_fams = set(family(p) for p, n, m in errs)
    if npe and not bad_fams:
        # identify the last class written before the crash and drop its family
        vargs = list(args) + ["-XDdev", "-verbose"]
        with open(argfn, "w", encoding="utf-8") as fh:
            fh.write("\n".join('"' + a + '"' for a in vargs) + "\n")
        rv = subprocess.run([JDK, "@" + argfn], capture_output=True, text=True, encoding="utf-8", errors="replace", cwd=root)
        allout = (rv.stdout or "") + (rv.stderr or "")
        with open(r"C:\Users\diema\AppData\Local\Temp\opencode\npe-verbose.log","w",encoding="utf-8") as fh:
            fh.write(allout[-30000:])
        checks = re.findall(r'\[checking (.+?)\]', allout)
        famkey = None
        if checks:
            last = checks[-1]
            cands = [k for k in active if last == k.replace("/", ".") or last.startswith(k.replace("/", ".") + ".")]
            if cands:
                famkey = max(cands, key=len)
        if famkey is None:
            print("NPE but no culprit family found; stopping")
            break
        print("NPE drop family", famkey)
        active.discard(famkey)
        continue
    new_active = active - bad_fams
    if new_active == active:
        break
    active = new_active
print("active families", len(active), "files", sum(len(fam[k]) for k in active))
with open(r"C:\Users\diema\AppData\Local\Temp\opencode\active-families.txt","w",encoding="utf-8") as fh:
    fh.write("\n".join(sorted(k[:-5] if k.endswith(".java") else k for k in active)))

