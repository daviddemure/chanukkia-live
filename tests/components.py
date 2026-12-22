"""Verify stable component geometry, localized controls and actual media state."""
from pathlib import Path
import os

from playwright.sync_api import sync_playwright


ROOT = Path(__file__).resolve().parents[1]
URL = (ROOT / 'app/src/main/assets/index.html').as_uri()


def bounds(control):
    return control.evaluate("""b => {
        const rect = b.getBoundingClientRect();
        const face = getComputedStyle(b, '::before');
        return [rect.width, rect.height, parseFloat(face.width), parseFloat(face.height)];
    }""")


def target(control, face=None):
    width, height, face_width, face_height = bounds(control)
    assert min(width, height) >= 48, (control, width, height)
    if face == 'icon':
        assert width == height == 48
        assert face_width == face_height == 40
        assert control.locator('svg path, svg circle, svg rect, svg polygon, svg line, svg polyline').count()
        glyph = control.locator('svg').bounding_box()
        hit = control.bounding_box()
        assert glyph['width'] == glyph['height'] == 20
        assert abs(glyph['x'] + 10 - (hit['x'] + 24)) <= 2
        assert abs(glyph['y'] + 10 - (hit['y'] + 24)) <= 1
    elif face == 'primary':
        assert face_height == height >= 48
    elif face == 'secondary':
        assert face_height == height - 8 >= 40


with sync_playwright() as pw:
    browser = pw.chromium.launch(channel=os.getenv('BROWSER_CHANNEL', 'chrome'))
    errors = []
    page = browser.new_page(locale='de', timezone_id='Europe/Berlin',
                            viewport={'width':393,'height':852}, reduced_motion='reduce')
    page.on('pageerror', lambda error: errors.append(str(error)))
    page.goto(URL)
    assert page.locator('#onboard42').evaluate('d => d.open')
    page.locator('#onboardSkip42').click()
    head = page.locator('.header-actions button')
    for button in head.all():
        target(button, 'icon')
        assert button.get_attribute('aria-label')
    assert head.nth(1).bounding_box()['x'] >= (
        head.first.bounding_box()['x'] + head.first.bounding_box()['width'])
    next_button = page.locator('#next')
    target(next_button, 'primary')
    rect = bounds(next_button)
    next_button.evaluate('b => b.disabled = true')
    assert bounds(next_button) == rect
    next_button.evaluate('b => b.disabled = false')
    next_button.hover()
    page.mouse.down()
    assert bounds(next_button) == rect
    page.mouse.move(391, 3)
    page.mouse.up()
    page.evaluate("forcePractice470=true;prefs.guided=false;prefs.muted=true;night=3;render();light()")
    page.locator('#ritualMore43 summary').click()
    reset = page.locator('#reset')
    target(reset, 'icon')
    reset.click()
    undo = page.locator('#undo42')
    target(undo, 'secondary')
    assert page.evaluate('state()') == 0
    undo.click()
    assert page.evaluate('state()') == 1

    page.locator('#musicLaunch46').click()
    close = page.locator('#closeMusic46')
    target(close, 'icon')
    music = page.locator('#music')
    target(music, 'icon')
    geometry = bounds(music)
    music.click()
    page.wait_for_function("!audio.paused && audio.currentTime>0 && $('music').dataset.icon==='square'")
    assert bounds(music) == geometry
    music.click()
    page.wait_for_function("audio.paused && $('music').dataset.icon==='play'")
    assert bounds(music) == geometry
    close.click()
    assert not page.locator('#musicDialog46').evaluate('d => d.open')
    assert page.locator('#musicLaunch46').evaluate('b => b === document.activeElement')

    page.locator('#tab-learning43').click()
    prayers = page.locator('#learningPrayers43 button[data-prayer462]')
    assert prayers.count() == 3
    for button in prayers.all():
        target(button, 'icon')
        assert button.evaluate("b => b.previousElementSibling.matches('h3')")
    page.locator('#otherPrayersTitle43').click()
    post = page.locator('#learnPost43')
    target(post, 'icon')
    assert post.evaluate("b => b.previousElementSibling.textContent.includes('HaNerot')")
    geometry = bounds(post)
    post.click()
    page.wait_for_function("!practice.paused && practice.currentTime>0 && $('learnPost43').dataset.icon==='square'")
    assert bounds(post) == geometry
    page.evaluate("practice.currentTime=practice.duration-0.1")
    page.wait_for_function("playingPrayer462===null && $('learnPost43').dataset.icon==='play'")
    assert bounds(post) == geometry

    page.evaluate("tab('ritual');prefs.muted=true;prefs.guided=false;light();render()")
    ritual_post = page.locator('#listenPost')
    target(ritual_post, 'icon')
    assert ritual_post.evaluate("b => b.previousElementSibling.textContent.includes('HaNerot')")
    ritual_post.click()
    page.wait_for_function("!practice.paused && practice.currentTime>0 && $('listenPost').dataset.icon==='square'")
    page.locator('#tab-calendar43').click()
    assert page.evaluate('practice.paused')
    page.locator('#card42').click()
    page.wait_for_function("!$('cardPreview42').hidden && !$('cardDownload42').parentElement.hidden")
    target(page.locator('#cardDownload42'), 'icon')
    assert page.locator('#cardDownload42').get_attribute('href').startswith('data:image/png;base64,')
    page.evaluate('enableNativeCardSharing()')
    target(page.locator('#cardShare42'), 'icon')

    page.locator('#tab-settings').click()
    target(page.locator('#theme'))
    toggle = page.locator('#eco470')
    before = bounds(toggle)[:2]
    assert min(before) >= 48 and toggle.get_attribute('role') == 'switch'
    toggle.click()
    assert bounds(toggle)[:2] == before
    for locale in ('de', 'en', 'he', 'fr', 'es', 'uk', 'nl'):
        page.evaluate("language=>{prefs.language=language;render()}", locale)
        for width in (320, 393, 560):
            page.set_viewport_size({'width':width,'height':852})
            for name in ('ritual', 'learning43', 'calendar43', 'knowledge', 'settings'):
                page.evaluate('tab', name)
                assert page.evaluate('document.documentElement.scrollWidth <= innerWidth+1'), (locale, width, name)
            assert all(button.get_attribute('aria-label') for button in head.all())
    page.evaluate("prefs.language='en';render();tab('ritual')")
    page.locator('#tab-ritual').focus()
    page.keyboard.press('ArrowRight')
    assert page.locator('#tab-learning43').get_attribute('aria-selected') == 'true'
    assert page.locator('#tab-learning43').evaluate('b => b === document.activeElement')
    page.keyboard.press('End')
    assert page.locator('#tab-knowledge').get_attribute('aria-selected') == 'true'
    assert not errors, errors
    print('Components OK: geometry, accessible names, navigation, seven locales, audio controls, reset, undo and card.')
    browser.close()
