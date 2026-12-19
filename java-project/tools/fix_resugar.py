import os, re, sys

base = sys.argv[1] if len(sys.argv) > 1 else r"C:\Users\diema\AppData\Local\Temp\opencode\vf-work"
MARK = "/* $VF: Unable to resugar constructor */"
assign_re = re.compile(r'^(\s*)(?:([\w.$<>\[\], ?]+?)\s+)?(\w+) = new ([\w.$]+);\s*$')
init_re = re.compile(r'^(\s*)(\w+)\.' + re.escape(MARK) + r'<init>\((.*)\);\s*$')

fixed_init = 0
fixed_new = 0
for dp, dn, fn in os.walk(base):
    for f in fn:
        if not f.endswith(".java"):
            continue
        p = os.path.join(dp, f)
        lines = open(p, encoding="utf-8", errors="replace").read().splitlines()
        cur_type = {}
        changed = False
        for i, line in enumerate(lines):
            m = assign_re.match(line)
            if m:
                indent, typ, var, t = m.groups()
                cur_type[var] = t
                lines[i] = f"{indent}{typ + ' ' if typ else ''}{var} = new {t}();"
                fixed_new += 1
                changed = True
                continue
            mi = init_re.match(line)
            if mi:
                indent, var, args = mi.groups()
                if var in cur_type:
                    lines[i] = f"{indent}{var} = new {cur_type[var]}({args});"
                    fixed_init += 1
                    changed = True
        if changed:
            open(p, "w", encoding="utf-8", newline="\n").write("\n".join(lines) + "\n")
print("new-without-args fixed:", fixed_new, "init calls fixed:", fixed_init)
