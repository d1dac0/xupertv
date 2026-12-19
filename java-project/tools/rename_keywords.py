import os, sys

base = sys.argv[1] if len(sys.argv) > 1 else r"C:\Users\diema\AppData\Local\Temp\opencode\vf-work"

def transform(text):
    out = []
    i = 0
    n = len(text)
    while i < n:
        ch = text[i]
        # line comment
        if text.startswith("//", i):
            j = text.find("\n", i)
            if j == -1:
                j = n
            out.append(text[i:j])
            i = j
            continue
        # block comment
        if text.startswith("/*", i):
            j = text.find("*/", i + 2)
            j = n if j == -1 else j + 2
            out.append(text[i:j])
            i = j
            continue
        # string / char literal
        if ch in "\"'":
            quote = ch
            j = i + 1
            while j < n:
                if text[j] == "\\":
                    j += 2
                    continue
                if text[j] == quote:
                    j += 1
                    break
                j += 1
            out.append(text[i:j])
            i = j
            continue
        # code: try keyword renames at this position
        if text.startswith("if", i) and (i == 0 or not (text[i-1].isalnum() or text[i-1] in "_$")) and i + 2 < n and (text[i+2] == "." or (text[i+2] == ";" and text[max(0,i-8):i].strip().endswith("package"))):
            out.append("if_")
            i += 2
            continue
        if text.startswith("do", i) and (i == 0 or not (text[i-1].isalnum() or text[i-1] in "_$")):
            nxt = text[i+2:i+5]
            after = text[i+2:]
            # do-while keyword: 'do' followed by whitespace and '{'
            stripped = after.lstrip()
            if not stripped.startswith("{"):
                out.append("do_")
                i += 2
                continue
        out.append(ch)
        i += 1
    return "".join(out)

changed = 0
for dp, dn, fn in os.walk(base):
    for f in fn:
        if not f.endswith(".java"):
            continue
        p = os.path.join(dp, f)
        t = open(p, encoding="utf-8", errors="replace").read()
        t2 = transform(t)
        if t2 != t:
            open(p, "w", encoding="utf-8", newline="\n").write(t2)
            changed += 1
print("files changed", changed)
# rename dir if -> if_
ifdir = os.path.join(base, "if")
if os.path.isdir(ifdir):
    os.rename(ifdir, os.path.join(base, "if_"))
    print("renamed if dir")
# rename files do*.java -> do_*.java in umeng proguard and analytics/pro
for sub in [r"com\umeng\message\proguard", r"com\umeng\analytics\pro"]:
    d = os.path.join(base, sub)
    if not os.path.isdir(d):
        continue
    for f in os.listdir(d):
        if f.endswith(".java") and (f == "do.java" or f.startswith("do$")):
            # do.java or do$X.java -> do_$X.java / do_.java
            new = "do_" + f[2:]
            os.rename(os.path.join(d, f), os.path.join(d, new))
            print("renamed", os.path.join(sub, f), "->", new)
