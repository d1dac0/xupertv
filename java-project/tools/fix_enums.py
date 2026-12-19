import os, re, sys

base = r"C:\Users\diema\AppData\Local\Temp\opencode\vf-work"

def read(p):
    return open(p, encoding="utf-8", errors="replace").read()

def write(p, t):
    open(p, "w", encoding="utf-8", newline="\n").write(t)

# find outer enums that have a "failed to inline enum fields" static block
outer_files = []
for dp, dn, fn in os.walk(base):
    for f in fn:
        if f.endswith(".java"):
            p = os.path.join(dp, f)
            t = read(p)
            if "Failed to inline enum fields" in t and re.search(r'(?m)^\s*(public )?enum \w+', t):
                outer_files.append(p)

print("outer enums", len(outer_files))

for p in outer_files:
    t = read(p)
    d = os.path.dirname(p)
    m = re.search(r'(?m)^(\s*)((?:public )?enum (\w+)[^{]*)\{', t)
    if not m:
        print("SKIP no enum decl", p)
        continue
    enum_name = m.group(3)
    # static block with assignments
    sb = re.search(r'(?m)^\s*static \{\n(.*?)^\s*\}\n', t, re.S)
    if not sb:
        print("SKIP no static block", p)
        continue
    block = sb.group(1)
    pairs = re.findall(r'([\w$]+) (\w+) = new \1\((.*?)\);\s*\n\s*(\w+) = \2;', block)
    if not pairs:
        print("SKIP no pairs", p)
        continue
    var2const = {}
    var2args = {}
    for cls, var, args, const in pairs:
        var2const[var] = const
        var2args[var] = args
    vm = re.search(r'\$VALUES = new \w+\{\s*([^}]*)\};', block)
    order = []
    if vm:
        order = [v.strip() for v in vm.group(1).split(",") if v.strip()]
    else:
        order = [v for _, v, _, _ in pairs]
    # read subclass bodies
    const_decls = []
    used_subclasses = []
    for var in order:
        const = var2const[var]
        args = var2args[var]
        # find subclass class name from pairs
        sub = None
        for cls, v, a, c in pairs:
            if v == var:
                sub = cls
        sp = os.path.join(d, sub + ".java")
        body = ""
        if os.path.exists(sp):
            st = read(sp)
            sm = re.search(r'(?m)^\s*(?:public )?enum ' + re.escape(sub) + r'[^{]*\{', st)
            if sm:
                # find matching closing brace from sm.end()-1
                i = st.index("{", sm.start())
                depth = 0
                j = i
                while j < len(st):
                    if st[j] == "{":
                        depth += 1
                    elif st[j] == "}":
                        depth -= 1
                        if depth == 0:
                            break
                    j += 1
                inner = st[i+1:j]
                # drop constructor X$N(...) {...}
                inner = re.sub(r'(?m)^\s*' + re.escape(sub) + r'\([^)]*\)\s*\{[^{}]*\}\n', '', inner)
                # strip leading/trailing blank lines
                body = inner.strip("\n")
        # indent body for constant body
        if body.strip():
            body_lines = ["   " + l if l.strip() else "" for l in body.splitlines()]
            body_txt = " {\n" + "\n".join(body_lines) + "\n   }"
        else:
            body_txt = ""
        const_decls.append(f"   {const}({args}){body_txt}")
        used_subclasses.append(sub)
    # replace constants section
    sec = re.search(r'(\{\s*\n)(.*?)(;\n)', t, re.S)
    if not sec:
        print("SKIP constants section", p)
        continue
    new_consts = ",\n".join(const_decls) + ";\n"
    t2 = t[:sec.start(2)] + new_consts + t[sec.end(3):]
    # remove static block
    t2 = re.sub(r'(?m)^\s*static \{\n.*?^\s*\}\n', '', t2, count=1, flags=re.S)
    # init $VALUES
    if "$VALUES" in t2:
        t2 = re.sub(r'(?m)^(\s*private static final \w+\[\] \$VALUES);', r'\1 = {' + ", ".join(var2const[v] for v in order) + '};', t2)
    # comment cleanup
    t2 = t2.replace("   // $VF: Failed to inline enum fields\n", "")
    t2 = re.sub(r'(?m)^\s*// Please report this to the Vineflower issue tracker.*\n', '', t2)
    write(p, t2)
    print("rewrote", os.path.relpath(p, base), "constants", [var2const[v] for v in order])
    for sub in used_subclasses:
        sp = os.path.join(d, sub + ".java")
        if os.path.exists(sp):
            os.remove(sp)
            print("   removed", sub + ".java")
