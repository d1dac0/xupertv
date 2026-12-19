import os, re, shutil, sys

SRC = r"C:\Users\diema\AppData\Local\Temp\opencode\vineflower-flat"
DST = r"C:\Users\diema\AppData\Local\Temp\opencode\vf-work2"

if os.path.exists(DST):
    shutil.rmtree(DST)
shutil.copytree(SRC, DST)
print("copied", SRC, "->", DST)

def read(p):
    return open(p, encoding="utf-8", errors="replace").read()

def write(p, t):
    open(p, "w", encoding="utf-8", newline="\n").write(t)

# ---------- 1. constructor resugar ----------
MARK = "/* $VF: Unable to resugar constructor */"
assign_re = re.compile(r'^(\s*)(?:([\w.$<>\[\], ?]+?)\s+)?(\w+) = new ([\w.$]+);\s*$')
init_re = re.compile(r'^(\s*)(\w+)\.' + re.escape(MARK) + r'<init>\((.*)\);\s*$')
fn1 = fi1 = 0
for dp, dn, fn in os.walk(DST):
    for f in fn:
        if not f.endswith(".java"):
            continue
        p = os.path.join(dp, f)
        lines = read(p).splitlines()
        cur = {}
        ch = False
        for i, line in enumerate(lines):
            m = assign_re.match(line)
            if m:
                ind, typ, var, t = m.groups()
                cur[var] = t
                lines[i] = f"{ind}{typ + ' ' if typ else ''}{var} = new {t}();"
                fn1 += 1
                ch = True
                continue
            mi = init_re.match(line)
            if mi and mi.group(2) in cur:
                ind, var, args = mi.groups()
                lines[i] = f"{ind}{var} = new {cur[var]}({args});"
                fi1 += 1
                ch = True
        if ch:
            write(p, "\n".join(lines) + "\n")
print("resugar: new fixed", fn1, "init fixed", fi1)

# ---------- 2. keyword renames ----------
def transform(text):
    out = []
    i = 0
    n = len(text)
    while i < n:
        if text.startswith("//", i):
            j = text.find("\n", i)
            j = n if j == -1 else j
            out.append(text[i:j]); i = j; continue
        if text.startswith("/*", i):
            j = text.find("*/", i + 2)
            j = n if j == -1 else j + 2
            out.append(text[i:j]); i = j; continue
        ch = text[i]
        if ch in "\"'":
            q = ch; j = i + 1
            while j < n:
                if text[j] == "\\":
                    j += 2; continue
                if text[j] == q:
                    j += 1; break
                j += 1
            out.append(text[i:j]); i = j; continue
        prev_ok = (i == 0 or not (text[i-1].isalnum() or text[i-1] in "_$"))
        if prev_ok and text.startswith("if", i) and i + 2 < n:
            if text[i+2] == "." or (text[i+2] == ";" and text[max(0, i-8):i].strip().endswith("package")):
                out.append("if_"); i += 2; continue
        if prev_ok and text.startswith("do", i):
            nxt = text[i+2:i+3]
            boundary = not nxt or not (nxt.isalnum() or nxt == "_")
            if boundary:
                after = text[i+2:].lstrip()
                before = text[max(0, i-10):i].rstrip()
                is_class = before.endswith(("class", "interface", "enum"))
                if not after.startswith("{") or is_class:
                    out.append("do_"); i += 2; continue
        out.append(ch); i += 1
    return "".join(out)
chg = 0
for dp, dn, fn in os.walk(DST):
    for f in fn:
        if not f.endswith(".java"):
            continue
        p = os.path.join(dp, f)
        t = read(p); t2 = transform(t)
        if t2 != t:
            write(p, t2); chg += 1
print("keyword rename files", chg)
ifdir = os.path.join(DST, "if")
if os.path.isdir(ifdir):
    os.rename(ifdir, os.path.join(DST, "if_"))
for sub in [r"com\umeng\message\proguard", r"com\umeng\analytics\pro"]:
    d = os.path.join(DST, sub)
    if not os.path.isdir(d):
        continue
    for f in os.listdir(d):
        if f.endswith(".java") and (f == "do.java" or f.startswith("do$")):
            os.rename(os.path.join(d, f), os.path.join(d, "do_" + f[2:]))

# ---------- 3. one-offs ----------
write(os.path.join(DST, r"o1\a$e.java"), """package o1;

public interface a$e {
   a$e a = new a$e$a();
   a$e b = new a$e$b();
   a$e c = new a$e$c();
   a$e d = b;

   void a(Throwable var1);
}
""")
print("fixed o1/a$e")

p = os.path.join(DST, r"nc\b.java")
t = read(p)
t = t.replace("""      for (var3 : ue.k.R(var3, new String[]{","}, false, 0, 6, null)) {
         if (ue.k.l(var3) ^ true) {
            this.e.add(ue.k.b0(var3).toString());
         }
      }""", """      for (String strItem : ue.k.R(var3, new String[]{","}, false, 0, 6, null)) {
         if (ue.k.l(strItem) ^ true) {
            this.e.add(ue.k.b0(strItem).toString());
         }
      }""")
write(p, t)
print("fixed nc/b")

p = os.path.join(DST, r"com\google\android\gms\internal\measurement\va.java")
t = read(p)
write(p, t)
print("fixed gms va")

p = os.path.join(DST, r"com\vod\ui\activity\VodDetailsActivity__TheRouter__Autowired.java")
t = read(p)
t = t.replace("""               var81./* $VF: Unable to resugar constructor */<init>(
                  "long", "extra_startTime", 0, "", "com.vod.ui.activity.VodDetailsActivity", "voiceStartTime", false, "No desc."
               );""", """               var81 = new b("long", "extra_startTime", 0, "", "com.vod.ui.activity.VodDetailsActivity", "voiceStartTime", false, "No desc.");""")
write(p, t)
print("fixed VodDetails autowired")

p = os.path.join(DST, r"com\efs\sdk\base\core\b\c.java")
t = read(p)
t = t.replace("""            for (var10 : a(var10, var7, var8)) {
               long var3 = this.d.getLong(var10, 0L);
               this.e.putLong(var10, var3 + var5);
            }""", """            for (String var11 : a(var10, var7, var8)) {
               long var3 = this.d.getLong(var11, 0L);
               this.e.putLong(var11, var3 + var5);
            }""")
write(p, t)
print("fixed efs c")

p = os.path.join(DST, r"com\umeng\message\proguard\do_.java")
t = read(p)
t = t.replace("final class do {", "final class do_ {")
write(p, t)
print("fixed umeng do_")

# extra one-offs
write(os.path.join(DST, r"androidx\core\widget\b.java"), """package androidx.core.widget;

import android.os.Build.VERSION;

public interface b {
   boolean P = VERSION.SDK_INT >= 27;
}
""")
write(os.path.join(DST, r"com\umeng\analytics\process\a.java"), """package com.umeng.analytics.process;

import com.umeng.analytics.pro.bd;

interface a {
   String a = bd.b().b("subp");
   String b = "id";
   String c = bd.b().b("subua");
   String d = ".db";
   String e = c + "%s" + ".db";
   int f = 1;
   int g = 1;
   String h = "_main_";
}
""")
p = os.path.join(DST, r"androidx\lifecycle\LiveData$LifecycleBoundObserver.java")
t = read(p)
t = t.replace("extends LiveData.androidx/lifecycle/LiveData$c", "extends LiveData$c")
write(p, t)
p = os.path.join(DST, r"com\bumptech\glide\i.java")
t = read(p)
t = t.replace("""      for (var2 : this.c.d(var1, var2)) {
         for (Class var6 : this.f.b(var2, var3)) {
            var4.add(new l1.i(var1, var2, var6, this.c.b(var1, var2), this.f.a(var2, var6), this.j));
         }
      }""", """      for (Class var5 : this.c.d(var1, var2)) {
         for (Class var6 : this.f.b(var5, var3)) {
            var4.add(new l1.i(var1, var5, var6, this.c.b(var1, var5), this.f.a(var5, var6), this.j));
         }
      }""")
write(p, t)
p = os.path.join(DST, r"com\google\android\gms\internal\measurement\va.java")
lines = read(p).splitlines()
for idx, line in enumerate(lines):
    if re.match(r'^\s*(?:\([^)]*\)\s*)?this\.c\[var2\];\s*$', line):
        lines[idx] = re.sub(r'^(\s*)(?:\([^)]*\)\s*)?this\.c\[var2\];\s*$', r'\1Object unused = this.c[var2];', line)
write(p, "\n".join(lines) + "\n")
p = os.path.join(DST, r"com\vod\ui\activity\VodDetailsActivity__TheRouter__Autowired.java")
t = read(p)
t = re.sub(r'var81\./\* \$VF: Unable to resugar constructor \*/<init>\(\s*(.*?)\s*\);', lambda m: "var81 = new b(" + " ".join(m.group(1).split()) + ");", t, flags=re.S)
write(p, t)
p = os.path.join(DST, r"com\efs\sdk\base\core\b\c.java")
t = read(p)
t = t.replace("for (var10 : a(var10, var7, var8)) {", "for (String var11 : a(var10, var7, var8)) {")
t = t.replace("long var3 = this.d.getLong(var10, 0L);\n               this.e.putLong(var10, var3 + var5);",
              "long var3 = this.d.getLong(var11, 0L);\n               this.e.putLong(var11, var3 + var5);")
write(p, t)
print("extra one-offs applied")

# ---------- 4. enums ----------
def const_names(t):
    m = re.search(r'(?m)^(?:public )?enum [\w$]+[^{]*\{', t)
    if not m:
        return None
    i = m.end(); depth = 0; j = i
    while j < len(t):
        ch = t[j]
        if ch in "({": depth += 1
        elif ch in ")}":
            if ch == "}" and depth == 0: break
            depth -= 1
        elif ch == ";" and depth == 0: break
        j += 1
    section = t[i:j]
    section = re.sub(r'\{[^{}]*\}', '', section, flags=re.S)
    names = []
    for part in section.split(","):
        part = part.strip()
        mm = re.match(r'(\w+)\s*(\(.*\))?$', part, re.S)
        if mm: names.append(mm.group(1))
    return names

def find_block(t, pos):
    i = t.index("{", pos)
    depth = 0; j = i
    while j < len(t):
        if t[j] == "{": depth += 1
        elif t[j] == "}":
            depth -= 1
            if depth == 0: return i, j
        j += 1
    return i, -1

outer = []
for dp, dn, fn in os.walk(DST):
    for f in fn:
        if f.endswith(".java"):
            p = os.path.join(dp, f)
            t = read(p)
            if "Failed to inline enum fields" in t and re.search(r'(?m)^(?:public )?enum [\w$]+', t):
                outer.append(p)
print("outer enums", len(outer))
for p in outer:
    t = read(p); d = os.path.dirname(p); rel = os.path.relpath(p, DST)
    em = re.search(r'(?m)^(?:public )?enum ([\w$]+)[^{]*\{', t)
    if not em:
        continue
    enum_name = em.group(1)
    sm = re.search(r'(?m)^\s*static \{\n', t)
    if not sm:
        continue
    bi, bj = find_block(t, sm.start())
    if bj == -1:
        continue
    block = t[bi+1:bj]
    pairs = re.findall(r'([\w$]+) (\w+) = new \1\((.*?)\);\s*\n\s*(\w+) = \2;', block)
    if not pairs:
        continue
    orig = const_names(t) or []
    cpairs = [x for x in pairs if x[3] in orig]
    if not cpairs:
        print("SKIP no const pairs", rel)
        continue
    var2const = {v: c for _, v, _, c in cpairs}
    var2args = {v: a for _, v, a, _ in cpairs}
    var2sub = {v: s for s, v, _, _ in cpairs}
    vm = re.search(r'\$VALUES = new [\w$]+\{\s*([^}]*)\};', block)
    order = [v.strip() for v in vm.group(1).split(",") if v.strip()] if vm else list(var2const)
    if any(v not in var2const for v in order):
        print("SKIP values mismatch", rel)
        continue
    decls = []; subs = []; ok = True
    for v in order:
        const = var2const[v]; args = var2args[v]; sub = var2sub[v]
        sp = os.path.join(d, sub + ".java")
        body = ""
        if sub != enum_name and os.path.exists(sp):
            st = read(sp)
            smm = re.search(r'(?m)^\s*(?:public )?enum ' + re.escape(sub) + r'[^{]*\{', st)
            if smm:
                i, j = find_block(st, smm.start())
                if j != -1:
                    inner = st[i+1:j]
                    inner = re.sub(r'(?m)^\s*' + re.escape(sub) + r'\([^)]*\)\s*\{[^{}]*\}\n', '', inner)
                    body = inner.strip("\n")
                subs.append(sp)
        elif sub != enum_name:
            ok = False
        bt = ""
        if body.strip():
            bt = " {\n" + "\n".join("   " + l if l.strip() else "" for l in body.splitlines()) + "\n   }"
        decls.append(f"   {const}({args}){bt}")
    if not ok:
        print("SKIP missing subclass", rel)
        continue
    i0 = em.end(); depth = 0; j0 = i0
    while j0 < len(t):
        ch = t[j0]
        if ch in "({": depth += 1
        elif ch in ")}":
            if ch == "}" and depth == 0: break
            depth -= 1
        elif ch == ";" and depth == 0: break
        j0 += 1
    if j0 >= len(t):
        print("SKIP no section end", rel)
        continue
    t2 = t[:i0] + "\n" + ",\n".join(decls) + ";\n" + t[j0+1:].lstrip("\n")
    # rebuild the static block leftovers
    rest = block
    for s, v, a, c in cpairs:
        rest = re.sub(r'(?m)^\s*' + re.escape(s) + r' ' + re.escape(v) + r' = new .*?;\n', '', rest)
        rest = re.sub(r'(?m)^\s*' + re.escape(c) + r' = ' + re.escape(v) + r';\n', '', rest)
    rest = re.sub(r'(?m)^\s*\$VALUES = .*?;\n', '', rest)
    for v, c in var2const.items():
        rest = re.sub(r'\b' + re.escape(v) + r'\b', c, rest)
    sm2 = re.search(r'(?m)^\s*static \{\n', t2)
    if sm2:
        bi2, bj2 = find_block(t2, sm2.start())
        repl = ("   static {\n" + rest.rstrip() + "\n   }\n") if rest.strip() else ""
        t2 = t2[:sm2.start()] + repl + t2[bj2+1:].lstrip("\n")
    if "$VALUES" in t2:
        t2 = re.sub(r'(?m)^(\s*private static final [\w$]+\[\] \$VALUES);', r'\1 = {' + ", ".join(var2const[v] for v in order) + '};', t2)
    t2 = t2.replace("   // $VF: Failed to inline enum fields\n", "")
    t2 = re.sub(r'(?m)^\s*// Please report this to the Vineflower issue tracker.*\n', '', t2)
    write(p, t2)
    for sp in subs:
        if os.path.exists(sp) and sp != p:
            os.remove(sp)
print("done")
