import os, subprocess, re, sys
from collections import Counter

root = r"C:\Users\diema\source\repos\xupertv\java-project"
src = sys.argv[1] if len(sys.argv) > 1 else r"C:\Users\diema\AppData\Local\Temp\opencode\vineflower-flat"
aj = r"C:\Users\diema\tools\android-sdk\platforms\android-36\android.jar"
rjar = os.path.join(root, "app", "build", "intermediates", "compile_and_runtime_not_namespaced_r_class_jar", "debug", "processDebugResources", "R.jar")
jar = r"C:\Users\diema\AppData\Local\Temp\opencode\xupertv-dex2jar.jar"
use_jar = "--use-jar" in sys.argv
files = [os.path.join(dp, f).replace("\\", "/") for dp, dn, fn in os.walk(src) for f in fn if f.endswith(".java")]
print("files", len(files))
out = r"C:\Users\diema\AppData\Local\Temp\opencode\vf-full-out"
os.makedirs(out, exist_ok=True)
argfn = r"C:\Users\diema\AppData\Local\Temp\opencode\vf-full-args.txt"
cp = [aj] + ([jar] if use_jar else []) + [rjar]
args = ["-proc:none", "-source", "8", "-target", "8", "-Xmaxerrs", "200000", "-Xlint:none",
        "-cp", ";".join(cp).replace("\\", "/"), "-d", out.replace("\\", "/")] + files
with open(argfn, "w", encoding="utf-8") as fh:
    fh.write("\n".join('"' + a + '"' for a in args) + "\n")
r = subprocess.run([r"C:\Users\diema\tools\jdk21\bin\javac.exe", "@" + argfn], capture_output=True, text=True, encoding="utf-8", errors="replace", cwd=root)
err = r.stderr
log = r"C:\Users\diema\AppData\Local\Temp\opencode\vf-full.log"
with open(log, "w", encoding="utf-8") as fh:
    fh.write(err)
errs = re.findall(r'^(.+?\.java):(\d+): error: (.*)$', err, re.M)
print("exit", r.returncode, "errors", len(errs), "log bytes", len(err))
c = Counter(p.replace("\\", "/").split("vineflower-flat/")[-1] for p, n, m in errs)
print("files with errors", len(c))
for f, n in c.most_common(20):
    print(f"{n:5} {f}")
k2 = Counter(re.sub(r'\d+', 'N', m.split(":")[0])[:80] for p, n, m in errs)
print("--- kinds ---")
for m, n in k2.most_common(15):
    print(f"{n:5} {m}")
