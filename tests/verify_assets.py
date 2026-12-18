"""Verify the current test assets and the packaged APK/AAB without extracting it."""
import hashlib
from pathlib import Path
import sys
import zipfile

root = Path(__file__).resolve().parents[1]
data = root / "app/src/main"
expected = {}
for line in (root / "tests/assets.sha256").read_text().splitlines():
    digest, name = line.split()
    raw = (data / name).read_bytes()
    if hashlib.sha256(raw).hexdigest() != digest:
        raise SystemExit(f"Unexpected asset: {name}")
    expected[name] = raw
if len(expected) != 8:
    raise SystemExit("Expected seven audio files and one icon")
expected["assets/index.html"] = (data / "assets/index.html").read_bytes()
for arg in sys.argv[1:]:
    with zipfile.ZipFile(arg) as archive:
        if archive.testzip() is not None:
            raise SystemExit(f"Invalid ZIP: {arg}")
        prefix = "base/" if arg.endswith(".aab") else ""
        for name, raw in expected.items():
            entry = prefix + name.replace("drawable-nodpi/", "drawable-nodpi-v4/")
            if name.startswith("res/"):
                # Resource optimization may shorten the icon's archive path.
                icons = [n for n in archive.namelist() if n.startswith(prefix+"res/") and n.endswith(".png")]
                if len(icons) != 1:
                    raise SystemExit(f"Unexpected icon set: {icons}")
                entry = icons[0]
            if archive.read(entry) != raw:
                raise SystemExit(f"Unexpected bytes in {arg}: {entry}")
        print(f"{arg}: all bundled assets verified")
print("Local media checksums OK")
