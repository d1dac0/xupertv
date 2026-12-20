"""Append the original APK dex files to a Gradle-built APK, align, and re-sign.

Usage: python hybridize.py <apk> <original-dex-dir> [keystore]
"""
import hashlib
import os
import subprocess
import sys
import zipfile

apk = sys.argv[1]
dexdir = sys.argv[2]
keystore = sys.argv[3] if len(sys.argv) > 3 else os.path.join(os.path.expanduser("~"), ".android", "debug.keystore")
ks_pass = "android"
key_pass = "android"
key_alias = "androiddebugkey"

# Optional release signing config: java-project/keystore.properties
props_path = os.path.join(os.path.dirname(os.path.abspath(__file__)), "keystore.properties")
if os.path.exists(props_path):
    props = {}
    with open(props_path) as prop_file:
        for line in prop_file:
            line = line.strip()
            if line and not line.startswith("#") and "=" in line:
                key, value = line.split("=", 1)
                props[key.strip()] = value.strip()
    if len(sys.argv) <= 3 and props.get("storeFile"):
        keystore = props["storeFile"]
    ks_pass = props.get("storePassword", ks_pass)
    key_pass = props.get("keyPassword", ks_pass)
    key_alias = props.get("keyAlias", key_alias)
sdk = os.environ.get("ANDROID_HOME") or os.environ.get("ANDROID_SDK_ROOT") or r"C:\Users\diema\tools\android-sdk"
build_tools = None
bt_root = os.path.join(sdk, "build-tools")
if os.path.isdir(bt_root):
    versions = sorted(os.listdir(bt_root), reverse=True)
    if versions:
        build_tools = os.path.join(bt_root, versions[0])
if not build_tools:
    sys.exit("build-tools not found under " + bt_root)
zipalign = os.path.join(build_tools, "zipalign.exe" if os.name == "nt" else "zipalign")
apksigner = os.path.join(build_tools, "apksigner.bat" if os.name == "nt" else "apksigner")

# Hashes of the dex files that get appended. If a previous run already
# appended them, drop those entries first so the task is idempotent instead of
# growing the APK with duplicate dex files on every run.
original_hashes = set()
for name in sorted(os.listdir(dexdir)):
    if name.endswith(".dex"):
        with open(os.path.join(dexdir, name), "rb") as dex_file:
            original_hashes.add(hashlib.sha256(dex_file.read()).hexdigest())

tmp = apk + ".tmp"
with zipfile.ZipFile(apk) as zin, zipfile.ZipFile(tmp, "w", zipfile.ZIP_DEFLATED) as zout:
    existing = set()
    for item in zin.infolist():
        data = zin.read(item.filename)
        if item.filename.startswith("classes") and item.filename.endswith(".dex"):
            if hashlib.sha256(data).hexdigest() in original_hashes:
                continue
        zout.writestr(item, data)
        existing.add(item.filename)
    n = 2
    for name in sorted(os.listdir(dexdir)):
        if not name.endswith(".dex"):
            continue
        entry = f"classes{n}.dex"
        while entry in existing:
            n += 1
            entry = f"classes{n}.dex"
        zout.write(os.path.join(dexdir, name), entry)
        print("added", name, "as", entry)
        existing.add(entry)
        n += 1
os.replace(tmp, apk)

aligned = apk + ".aligned"
subprocess.run([zipalign, "-f", "4", apk, aligned], check=True)
signed = apk + ".signed"
subprocess.run([apksigner, "sign", "--ks", keystore, "--ks-pass", "pass:" + ks_pass,
                "--key-pass", "pass:" + key_pass, "--ks-key-alias", key_alias,
                "--out", signed, aligned], check=True)
os.replace(signed, apk)
os.remove(aligned)
print("hybrid APK ready:", apk)
