"""Run against bundled files in a clean browser context. Never use a personal profile."""
import os
import re
from datetime import date, timedelta
from pathlib import Path
from playwright.sync_api import sync_playwright

root = Path(__file__).resolve().parents[1]
url = (root / "app/src/main/assets/index.html").as_uri()
build_config = (root / "app/build.gradle").read_text(encoding="utf-8")
version = re.search(r"versionName\s*=\s*'([^']+)'", build_config).group(1)
out = root / "qa-output"
out.mkdir(exist_ok=True)
errors = []
with sync_playwright() as pw:
    browser = pw.chromium.launch(channel=os.getenv("BROWSER_CHANNEL", "chrome"))
    print("Chrome", browser.version, flush=True)
    for lang in ("de", "en", "he", "fr", "es", "uk", "nl"):
        p = browser.new_page(locale=lang, viewport={"width": 390, "height": 844},
                             timezone_id="Europe/Berlin", device_scale_factor=2)
        p.set_default_timeout(12000)
        p.on("pageerror", lambda e: errors.append(str(e)))
        p.on("request", lambda r: errors.append(r.url) if r.url.startswith("http") else None)
        p.goto(url)
        js = p.evaluate
        assert js("prefs.language") == lang
        assert js("!!document.querySelector('#audioCredits a[href*=IdelsohnTunes]')")
        assert js("!!document.querySelector('#audioCredits a[href*=espeak-ng]')")
        assert js("document.documentElement.dir==='rtl'") == (lang == "he")
        p.locator("#onboardSkip42").click()
        assert js("!prefs.locationConfirmed470 && prefs.burn===30 && isPractice470()")
        assert js("document.querySelectorAll('#candles .candle[aria-label]').length") == 9
        for tab in js("[...tabs43,'settings']"):
            js("id=>tab(id)", tab)
            assert js("id=>!$(id).hidden", tab)
        assert f" {version} · " in p.locator("#settingsVersion").inner_text()
        js("tab('ritual');prefs.muted=true;prefs.guided=false;night=8;render()")
        js("for (let i=0;i<9;i++) light()")
        assert js("state()===9")
        assert js("Object.keys(JSON.parse(localStorage['chanlive.records'])).length===0")
        p.screenshot(path=out / f"{lang}-portrait.png")
        js("reflection470(true)")
        p.set_viewport_size({"width": 844, "height": 390})
        p.wait_for_function("landscape.matches && reflectionActive472")
        assert js("exit470.getAttribute('aria-hidden')==='true'")
        p.screenshot(path=out / f"{lang}-landscape.png")
        p.keyboard.press("Escape")
        assert js("state()===9 && !reflectionActive472")
        print(lang, "navigation, practice, reflection OK", flush=True)
        p.close()
    p = browser.new_page(locale="de", timezone_id="Europe/Berlin")
    p.on("pageerror", lambda e: errors.append(str(e)))
    p.goto(url)
    js = p.evaluate
    js("closeOnboard();prefs.locationConfirmed470=true;prefs.muted=true;prefs.guided=true;persist()")
    for n in range(1,9):
        p.clock.set_fixed_time(f"2026-12-{n+3:02d}T19:00:00Z")
        p.reload()
        print("festival", n, js("[key(),auto(),seq()]"), flush=True)
        assert js("key()") == f"2026:{n}"
        order = [4] + [8,7,6,5,3,2,1,0][:n][::-1]
        assert js("seq()") == order
        js("clickCandle(4);light()")
        assert js("state()") == 1
        js("$('confirmPrayer').click()")
        for candle in order[1:]:
            js("i=>clickCandle(i)", candle)
        assert js("state()") == n+1
        js("$('finishPrayer').click()")
    p.reload()
    assert js("state()===9 && Object.keys(records).length===8")
    js("$('makeBackup42').click()")
    backup = js("$('backup42').value")
    js("$('backup42').value='{}';$('restore42').click()")
    assert js("state()===9")
    js("s=>{records={};$('backup42').value=s;$('restore42').click()}", backup)
    assert js("state()===0")
    js("$('restore42').click()")
    assert js("state()===9 && Object.keys(records).length===8")
    print("backup OK", flush=True)
    js("tab('learning43');prefs.speed=0.5;prefs.repeat=true")
    for idx in ("0","1","2","post"):
        js("id=>togglePrayer462('learn:'+id,true)",idx)
        p.wait_for_function("!practice.paused && practice.currentTime>0 && practice.duration>1",timeout=12000)
        assert js("practice.loop && practice.playbackRate===0.5")
        js("stopPrayer()")
        assert js("practice.paused && practice.currentTime===0")
    js("tab('ritual');togglePrayer462('ritual:0',false)")
    p.wait_for_function("!practice.paused && practice.currentTime>0")
    assert js("practice.playbackRate===1 && !practice.loop")
    js("practice.currentTime=practice.duration-0.15")
    p.wait_for_function("playingPrayer462===null")
    for track in ("maoz-tzur","maoz-ambient","light-meditation"):
        js("t=>{prefs.track=t+'.m4a';audio.src=prefs.track;prefs.muted=false;start()}",track)
        p.wait_for_function("!audio.paused && audio.currentTime>0 && audio.duration>1", timeout=12000)
        js("togglePrayer462('ritual:0',false)")
        assert js("audio.paused")
        js("stopPrayer()")
    print("seven audio files, speed, loop, stop, end, music interruption OK")
    festival = browser.new_page(locale="de", timezone_id="Europe/Berlin")
    festival.on("pageerror", lambda e: errors.append(str(e)))
    first_night = date(2027, 12, 24)
    festival.clock.set_fixed_time(f"{first_night.isoformat()}T19:00:00Z")
    festival.goto(url)
    festival.evaluate(
        "closeOnboard();prefs.locationConfirmed470=true;prefs.muted=true;prefs.guided=true;persist()"
    )
    for offset in range(8):
        evening = first_night + timedelta(days=offset)
        festival.clock.set_fixed_time(f"{evening.isoformat()}T19:00:00Z")
        festival.reload()
        night = offset + 1
        assert festival.evaluate("key()") == f"2027:{night}"
        assert festival.evaluate("festival43().todayNight") == night
        assert not festival.evaluate("isPractice470()")
    assert festival.evaluate(
        "(()=>{const first=lighting(2027,1), second=lighting(2027,2);"
        "return first.dow===5 && first.sun!==null && first.at!==null &&"
        "first.sun-first.at===prefs.offset*60000 && second.dow===6 &&"
        "second.dark!==null && +second.at===+second.dark})()"
    )
    festival.clock.set_fixed_time("2028-01-01T19:00:00Z")
    festival.reload()
    assert festival.evaluate("festival43().todayNight") == 0
    assert festival.evaluate("isPractice470()")
    assert festival.evaluate("key()") == "practice:2028:1"
    festival.evaluate("light()")
    assert festival.evaluate("Object.keys(JSON.parse(localStorage['chanlive.records'])).length") == 0
    festival.clock.set_fixed_time("2028-01-02T19:00:00Z")
    festival.reload()
    assert festival.evaluate("isPractice470()")
    festival.close()
    print("Chanukka 2027, Shabbat and the year boundary OK")
    browser.close()
    assert not errors, errors
