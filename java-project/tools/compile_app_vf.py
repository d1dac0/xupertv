import os, subprocess, re, sys
from collections import Counter

root = r"C:\Users\diema\source\repos\xupertv\java-project"
src = sys.argv[1] if len(sys.argv) > 1 else r"C:\Users\diema\AppData\Local\Temp\opencode\app-src"
aj = r"C:\Users\diema\tools\android-sdk\platforms\android-36\android.jar"
rjar = os.path.join(root, "app", "build", "intermediates", "compile_and_runtime_not_namespaced_r_class_jar", "debug", "processDebugResources", "R.jar")
jar = r"C:\Users\diema\AppData\Local\Temp\opencode\xupertv-dex2jar.jar"
app_pkgs = ["adimage", "advertlib", "bigbee", "brasiltv", "component", "core", "dcs", "download", "interactive", "ixuea", "live", "login", "main", "mine", "mobile", "module", "open", "push", "request", "swlauthnew", "titan", "titans", "utils", "uyumao", "vod", "widget", "youth", "lzy", "therouter"]
files = []
for p in app_pkgs:
    base = os.path.join(src, "com", p)
    if not os.path.isdir(base):
        continue
    for dp, dn, fn in os.walk(base):
        for f in fn:
            if f.endswith(".java"):
                files.append(os.path.join(dp, f).replace("\\", "/"))
print("files", len(files))
out = r"C:\Users\diema\AppData\Local\Temp\opencode\app-test-out"
os.makedirs(out, exist_ok=True)
argfn = r"C:\Users\diema\AppData\Local\Temp\opencode\app-test-args.txt"
args = ["-proc:none", "-source", "8", "-target", "8", "-Xmaxerrs", "100000", "-Xlint:none",
        "-cp", ";".join([aj, jar, rjar]).replace("\\", "/"), "-d", out.replace("\\", "/")] + files
with open(argfn, "w", encoding="utf-8") as fh:
    fh.write("\n".join('"' + a + '"' for a in args) + "\n")
r = subprocess.run([r"C:\Users\diema\tools\jdk21\bin\javac.exe", "@" + argfn], capture_output=True, text=True, encoding="utf-8", errors="replace", cwd=root)
err = r.stderr
log = r"C:\Users\diema\AppData\Local\Temp\opencode\app-test.log"
with open(log, "w", encoding="utf-8") as fh:
    fh.write(err)
errs = re.findall(r'^(.+?\.java):(\d+): error: (.*)$', err, re.M)
print("exit", r.returncode, "errors", len(errs))
c = Counter(p.replace("\\", "/").split("app-src/")[-1].split("vineflower-src/")[-1] for p, n, m in errs)
for f, n in c.most_common(20):
    print(f"{n:5} {f}")
k2 = Counter(re.sub(r'\d+', 'N', m.split(":")[0])[:80] for p, n, m in errs)
print("--- kinds ---")
for m, n in k2.most_common(15):
    print(f"{n:5} {m}")
