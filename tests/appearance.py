"""Verify independent themes, accessible accents and offline appearance persistence."""
import os
from pathlib import Path

from playwright.sync_api import sync_playwright


URL = (Path(__file__).resolve().parents[1] / 'app/src/main/assets/index.html').as_uri()
ACCENTS = ('default', 'system', 'brass', 'gold', 'israel', 'silver', 'sage',
           'teal', 'violet', 'rose', 'copper', 'custom')


def check_roles(page):
    assert page.evaluate("""() => {
        const s = getComputedStyle(document.documentElement);
        const color = key => s.getPropertyValue('--' + key).trim();
        const lum = hex => [1,3,5].map(i => parseInt(hex.slice(i,i+2),16) / 255)
            .map(x => x <= .04045 ? x / 12.92 : ((x + .055) / 1.055) ** 2.4)
            .reduce((sum, x, i) => sum + x * [.2126,.7152,.0722][i], 0);
        const contrast = (a,b) => {
            const values = [lum(color(a)), lum(color(b))];
            return (Math.max(...values) + .05) / (Math.min(...values) + .05);
        };
        return [['primary','on-primary'], ['primary-container','on-primary-container'],
            ...['surface','surface-container','surface-container-high','surface-field']
                .flatMap(bg => [['primary',bg], ['on-surface',bg], ['on-surface-variant',bg]])]
            .every(([a,b]) => contrast(a,b) >= 4.5) &&
            ['surface','surface-container','surface-field'].every(bg=>contrast('outline',bg)>=3) &&
            contrast('brand','surface') >= 4.5 &&
            contrast('brand-on-container','surface-container') >= 4.5;
    }"""), page.evaluate('[prefs.theme, prefs.accent, prefs.accentColor]')


def scene(page):
    return page.evaluate("""() => {
        const stage = $('stage');
        return [getComputedStyle(stage).background, getComputedStyle(stage).boxShadow,
            stage.querySelector('svg').outerHTML, getComputedStyle(stage.querySelector('.marker')).stroke];
    }""")


with sync_playwright() as pw:
    browser = pw.chromium.launch(channel=os.getenv('BROWSER_CHANNEL', 'chrome'))
    page = browser.new_page(locale='de', color_scheme='light', reduced_motion='reduce',
                            viewport={'width': 390, 'height': 844})
    errors = []
    page.on('pageerror', lambda error: errors.append(str(error)))
    page.goto(URL)
    page.locator('#onboardSkip42').click()

    def settings():
        page.locator('#tab-settings').click()
        assert page.locator('#theme').is_visible()

    settings()
    theme = page.locator('#theme')
    accent = page.locator('#accent')
    assert accent.locator('option').evaluate_all('(nodes) => nodes.map(n => n.value)') == list(ACCENTS)
    assert page.locator('#accentSample').get_attribute('aria-pressed') == 'false'
    page.locator('#accentSample').click()
    assert page.locator('#accentSample').get_attribute('aria-pressed') == 'true'
    for mode, media, effective in [('light','dark','light'), ('dark','light','dark'),
                                   ('oled','light','oled'), ('system','light','light'),
                                   ('system','dark','dark')]:
        page.emulate_media(color_scheme=media)
        theme.select_option(mode)
        page.wait_for_function('(mode) => document.documentElement.dataset.palette === mode', arg=effective)
        accent.select_option('default')
        original = scene(page)
        brand = page.evaluate("getComputedStyle(document.querySelector('header h1')).color")
        primary = page.evaluate("getComputedStyle($('accentSample'), '::before').backgroundColor")
        for choice in ACCENTS:
            accent.select_option(choice)
            if choice == 'israel':
                assert page.evaluate("getComputedStyle($('accentSample'), '::before').backgroundColor") != primary
            if choice == 'system':
                assert page.locator('#accentFallback').is_visible()
                assert page.evaluate("getComputedStyle($('accentSample'), '::before').backgroundColor") == primary
            if choice == 'custom':
                for color in ('#000000', '#ffffff', '#dddd00', '#004499'):
                    page.locator('#accentColor').fill(color)
                    check_roles(page)
            assert page.evaluate("getComputedStyle(document.querySelector('header h1')).color") == brand
            check_roles(page)
            assert scene(page) == original
        if mode == 'oled':
            assert page.evaluate("getComputedStyle(document.body).backgroundColor") == 'rgb(0, 0, 0)'

    theme.select_option('oled')
    page.reload()
    settings()
    assert theme.input_value() == 'oled'
    assert accent.input_value() == 'custom'
    assert page.locator('#accentColor').input_value() == '#004499'
    assert page.evaluate("JSON.parse(localStorage['chanlive.prefs']).accentColor") == '#004499'
    assert page.locator('#accentSample').get_attribute('aria-pressed') == 'false'

    page.evaluate("""() => {
        $('makeBackup42').click();
        $('accent').value = 'gold';
        $('accent').dispatchEvent(new Event('change'));
        $('restore42').click();
        $('restore42').click();
    }""")
    assert accent.input_value() == 'custom'
    assert page.locator('#accentColor').input_value() == '#004499'
    assert page.evaluate("""() => {
        const backup = JSON.parse($('backup42').value);
        delete backup.prefs.accent;
        delete backup.prefs.accentColor;
        return appearance.valid(validateBackup(backup).p);
    }""")

    for language in ('de', 'en', 'he', 'fr', 'es', 'uk', 'nl'):
        page.evaluate('language => { prefs.language = language; render(); }', language)
        assert page.locator('#accentLabel').inner_text()
        assert page.locator('#accentSample').inner_text()
        assert page.evaluate("document.documentElement.dir === 'rtl'") == (language == 'he')
        assert page.evaluate('document.documentElement.scrollWidth <= innerWidth + 1')

    theme.select_option('system')
    accent.select_option('system')
    page.evaluate("""updateAndroidAppearance(false,
        ['#006847','#ffffff','#b0f2d2','#002113'],
        ['#94d6b7','#003825','#005138','#b0f2d2'])""")
    assert not page.locator('#accentFallback').is_visible()
    assert page.evaluate("document.documentElement.dataset.palette") == 'light'
    assert page.evaluate("document.documentElement.style.getPropertyValue('--primary')") == '#006847'
    theme.select_option('dark')
    assert page.evaluate("document.documentElement.style.getPropertyValue('--primary')") == '#94d6b7'
    theme.select_option('system')
    page.evaluate('updateAndroidAppearance(true, null, null)')
    assert page.locator('#accentFallback').is_visible()
    assert page.evaluate("document.documentElement.dataset.palette") == 'dark'

    page.evaluate("""() => {
        const saved = JSON.parse(localStorage['chanlive.prefs']);
        localStorage.setItem('chanlive.prefs', JSON.stringify({
            ...saved, theme: 'invalid', accent: '__proto__', accentColor: 'invalid'
        }));
    }""")
    page.reload()
    settings()
    assert theme.input_value() == 'system'
    assert accent.input_value() == 'default'
    assert not errors, errors
    browser.close()
    print('Appearance OK: light, dark, OLED, system light/dark, 12 sources, contrast, scene isolation, '
          'local storage, backup, seven locales, Android payload and fallback.')
