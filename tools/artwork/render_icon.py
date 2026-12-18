"""Generate the shared launcher and store icon from the original CC0 SVG."""
from pathlib import Path
import io
from PIL import Image
from playwright.sync_api import sync_playwright

root = Path(__file__).resolve().parents[2]
svg = root / "artwork" / "chanukkia-live.svg"
with sync_playwright() as pw:
    browser = pw.chromium.launch(channel="chrome")
    page = browser.new_page(viewport={"width": 512, "height": 512}, device_scale_factor=1)
    page.set_content("<style>html,body{margin:0;line-height:0}</style>"+svg.read_text(encoding="utf-8"))
    data = page.screenshot()
    assert Image.open(io.BytesIO(data)).size == (512, 512)
    browser.close()

destinations = [root / "app/src/main/res/drawable-nodpi/icon.png"]
destinations += sorted((root / "fastlane/metadata/android").glob("*/title.txt"))
for destination in destinations:
    if destination.suffix == ".txt":
        destination = destination.parent / "images/icon.png"
    destination.parent.mkdir(parents=True, exist_ok=True)
    destination.write_bytes(data)
