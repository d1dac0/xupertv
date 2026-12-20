#!/usr/bin/env python3
"""Source coverage report for the hybrid XuperTV build.

Counts the classes built from source against the classes of the original APK
(``app/libs/xupertv-classes.jar``, a compileOnly jar that mirrors the original
dex) and lists the packages that are still binary-only.

This is a report, not a gate: it always exits 0.

Usage:
    python java-project/tools/source_coverage.py
    python java-project/tools/source_coverage.py --markdown
    python java-project/tools/source_coverage.py --all-packages   # keep third-party packages
"""

import argparse
import re
import sys
import zipfile
from collections import Counter
from pathlib import Path

PROJECT = Path(__file__).resolve().parents[1]
DEFAULT_SOURCE = PROJECT / "app" / "src" / "main" / "java"
DEFAULT_JAR = PROJECT / "app" / "libs" / "xupertv-classes.jar"

# Generated resource classes are not app code and are not counted on either side.
R_FILE = re.compile(r"^R(\$.*)?\.java$")

# Packages that are third-party libraries packaged in the APK. They are not part
# of the app's own binary-only surface, so the package ranking hides them by
# default. Obfuscated libraries that live in short packages (a0, b1, ...) cannot
# be told apart from the app's own obfuscated code and stay in the ranking.
THIRD_PARTY_PREFIXES = (
    "android",
    "androidx",
    "com.android",
    "com.airbnb",
    "com.bumptech",
    "com.facebook",
    "com.google",
    "com.huawei",
    "com.meizu",
    "com.squareup",
    "com.tencent",
    "com.umeng",
    "com.xiaomi",
    "dagger",
    "io.reactivex",
    "javax",
    "junit",
    "kotlin",
    "kotlinx",
    "okhttp3",
    "okio",
    "org.apache",
    "org.bouncycastle",
    "org.greenrobot",
    "org.intellij",
    "org.jetbrains",
    "org.json",
    "org.junit",
    "org.xmlpull",
    "retrofit2",
)


def collect_source_classes(source_dir):
    """Return {fqn: path} for every .java file under source_dir, minus R classes."""
    classes = {}
    for path in sorted(source_dir.rglob("*.java")):
        if R_FILE.match(path.name):
            continue
        rel = path.relative_to(source_dir).with_suffix("")
        classes[".".join(rel.parts)] = path
    return classes


def collect_jar_classes(jar_path):
    """Return the list of class names in the jar (entries ending in .class)."""
    with zipfile.ZipFile(jar_path) as jar:
        return [
            name[:-6].replace("/", ".")
            for name in jar.namelist()
            if name.endswith(".class") and not name.endswith("/")
        ]


def package_of(fqn):
    return fqn.rsplit(".", 1)[0] if "." in fqn else "(default)"


def is_third_party(package):
    return any(
        package == prefix or package.startswith(prefix + ".")
        for prefix in THIRD_PARTY_PREFIXES
    )


def is_source_backed(class_name, source_fqns):
    """True when a source class with the same top-level name exists in the package.

    Inner and anonymous classes (``Foo$1``, ``Foo$Bar``) count as backed by
    ``Foo.java``.
    """
    if class_name in source_fqns:
        return True
    package = package_of(class_name)
    simple = class_name.rsplit(".", 1)[-1]
    top_level = simple.split("$", 1)[0]
    return f"{package}.{top_level}" in source_fqns


def build_report(source_dir, jar_path, hide_third_party):
    source = collect_source_classes(source_dir)
    jar_classes = collect_jar_classes(jar_path)
    source_fqns = set(source)

    total = len(jar_classes)
    source_count = len(source)
    backed = sum(1 for name in jar_classes if is_source_backed(name, source_fqns))
    binary_only = total - backed
    percent = source_count * 100.0 / total if total else 0.0
    backed_percent = backed * 100.0 / total if total else 0.0

    package_counts = Counter(
        package_of(name) for name in jar_classes if not is_source_backed(name, source_fqns)
    )
    ranked = [
        (package, count)
        for package, count in package_counts.most_common()
        if not (hide_third_party and is_third_party(package))
    ][:15]

    # Source classes with no matching jar entry (stubs and renamed classes).
    jar_fqns = set(jar_classes)
    source_only = sorted(
        name for name in source_fqns if not any(j == name or j.startswith(name + "$") for j in jar_fqns)
    )

    return {
        "source_dir": source_dir,
        "jar_path": jar_path,
        "source_count": source_count,
        "total": total,
        "backed": backed,
        "binary_only": binary_only,
        "percent": percent,
        "backed_percent": backed_percent,
        "ranked": ranked,
        "hidden_third_party": sum(
            count
            for package, count in package_counts.items()
            if is_third_party(package)
        ),
        "source_only": source_only,
        "hide_third_party": hide_third_party,
    }


def render_text(report):
    lines = [
        "XuperTV hybrid source coverage",
        f"  source: {report['source_dir']}",
        f"  jar:    {report['jar_path']}",
        "",
        f"  source classes (no R):   {report['source_count']}",
        f"  total classes (jar):     {report['total']}",
        f"  source / total:          {report['percent']:.1f}%",
        f"  source-backed classes:   {report['backed']} ({report['backed_percent']:.1f}% of jar, inner classes included)",
        f"  binary-only classes:     {report['binary_only']}",
        f"  source-only classes:     {len(report['source_only'])} (stubs or renamed, no jar entry)",
    ]
    if report["hide_third_party"]:
        lines.append(
            f"  third-party classes hidden from the ranking: {report['hidden_third_party']}"
        )
    lines += ["", "  Top 15 binary-only packages:"]
    width = max((len(package) for package, _ in report["ranked"]), default=7)
    for package, count in report["ranked"]:
        lines.append(f"    {package.ljust(width)}  {count:6d}")
    return "\n".join(lines)


def render_markdown(report):
    lines = [
        "### Source coverage",
        "",
        "| Metric | Value |",
        "| --- | --- |",
        f"| Source classes (`app/src/main/java`, no `R`) | {report['source_count']} |",
        f"| Total classes (`xupertv-classes.jar`) | {report['total']} |",
        f"| Source / total | {report['percent']:.1f}% |",
        f"| Source-backed classes (inner classes included) | {report['backed']} ({report['backed_percent']:.1f}%) |",
        f"| Binary-only classes | {report['binary_only']} |",
        f"| Source-only classes (no jar entry) | {len(report['source_only'])} |",
    ]
    if report["hide_third_party"]:
        lines.append(
            f"| Third-party classes hidden from the ranking | {report['hidden_third_party']} |"
        )
    lines += [
        "",
        "Top binary-only packages:",
        "",
        "| Package | Binary-only classes |",
        "| --- | ---: |",
    ]
    for package, count in report["ranked"]:
        lines.append(f"| `{package}` | {count} |")
    return "\n".join(lines)


def main(argv=None):
    parser = argparse.ArgumentParser(
        description="Report source coverage of the hybrid XuperTV build (never fails)."
    )
    parser.add_argument(
        "--markdown", action="store_true", help="print a Markdown report for an issue"
    )
    parser.add_argument(
        "--all-packages",
        action="store_true",
        help="keep third-party packages in the binary-only ranking",
    )
    parser.add_argument(
        "--source-dir", type=Path, default=DEFAULT_SOURCE, help="source root (default: app/src/main/java)"
    )
    parser.add_argument(
        "--jar", type=Path, default=DEFAULT_JAR, help="classes jar (default: app/libs/xupertv-classes.jar)"
    )
    args = parser.parse_args(argv)

    try:
        report = build_report(args.source_dir, args.jar, not args.all_packages)
    except (OSError, zipfile.BadZipFile) as exc:
        print(f"source_coverage: cannot read input: {exc}", file=sys.stderr)
        return 0
    print(render_markdown(report) if args.markdown else render_text(report))
    return 0


if __name__ == "__main__":
    sys.exit(main())
