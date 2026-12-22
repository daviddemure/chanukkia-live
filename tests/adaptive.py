"""Exercise localization, reflow, full-screen state and zoom in a clean browser."""
import os
from pathlib import Path

from playwright.sync_api import sync_playwright


ROOT = Path(__file__).resolve().parents[1]
URL = (ROOT / 'app/src/main/assets/index.html').as_uri()
LANGUAGES = ('de', 'en', 'he', 'fr', 'es', 'uk', 'nl')
TABS = ('ritual', 'learning43', 'calendar43', 'knowledge', 'settings')
VIEWPORTS = ((320, 740), (360, 800), (393, 852), (430, 932), (768, 1024), (1024, 640))
CAPTURE = os.getenv('ADAPTIVE_CAPTURE')
CHECK_LAYOUT = """() => {
    const problems=[];
    const width=document.documentElement.clientWidth;
    const visible=e=>e.getClientRects().length && getComputedStyle(e).visibility!=='hidden';
    if(document.documentElement.scrollWidth>width+1)
        problems.push('viewport: '+document.documentElement.scrollWidth+' > '+width);
    for(const element of document.querySelectorAll(
        'button, .button, label, select, summary, h1, h2, h3, p, .select-value, .category-label, input[role="switch"]'
    )){
        if(!visible(element)||element.closest('[inert], .stage'))continue;
        const box=element.getBoundingClientRect(), name=element.id||element.tagName;
        if(box.left < -1 || box.right > width+1)
            problems.push(name+' outside viewport: '+Math.round(box.left)+'…'+Math.round(box.right));
        if(element.matches('button, .button, select, summary, input[role="switch"]') &&
            (box.width<47.9 || box.height<47.9))
            problems.push(name+' touch area '+box.width+'×'+box.height);
        if(element.matches('select, input'))continue;
        const walker=document.createTreeWalker(element,NodeFilter.SHOW_TEXT);
        while(walker.nextNode()){
            const node=walker.currentNode;
            if(!node.nodeValue.trim()||node.parentElement.closest('svg, select, [hidden]'))continue;
            const range=document.createRange();
            range.selectNodeContents(node);
            for(const line of range.getClientRects()){
                if(line.width>0 && (line.left<box.left-2 || line.right>box.right+2)){
                    problems.push(name+' text overflow: '+node.nodeValue.trim().slice(0,90));
                    break;
                }
            }
        }
        if(element.scrollHeight>element.clientHeight+3 &&
            element.matches('button, .button, summary, .select-value'))
            problems.push(name+' vertical text clipping: '+element.innerText.slice(0,90));
    }
    return problems.slice(0,16);
}"""
PSEUDO = """() => {
    const items=[];
    const walker=document.createTreeWalker(document.body,NodeFilter.SHOW_TEXT);
    while(walker.nextNode()){
        const node=walker.currentNode, host=node.parentElement;
        if(!host||host.closest('script, style, svg, select, .hebrew, .translit, .translation, .translation43 p'))continue;
        const text=node.nodeValue.trim(), count=[...text].length;
        if(count<5 || !/\\p{L}/u.test(text))continue;
        const filler=/[\\u0590-\\u05ff]/.test(text)?' טקסט ארוך':' ßŵïđë';
        const extra=[...filler.repeat(Math.ceil(count/9)+1)].slice(0,Math.round(count*.4)).join('');
        items.push([node,node.nodeValue]);
        node.nodeValue=node.nodeValue.replace(text,text+extra);
    }
    window.restorePseudo=()=>items.forEach(([node,value])=>node.nodeValue=value);
    return items.length;
}"""


def check(page, context):
    problems = page.evaluate(CHECK_LAYOUT)
    assert not problems, (context, problems)


def capture(page, name):
    if CAPTURE:
        directory = Path(CAPTURE)
        directory.mkdir(parents=True, exist_ok=True)
        page.screenshot(path=directory / (name + '.png'), animations='disabled')


def view(page, tab):
    page.evaluate("""tabName => {
        tab(tabName);
        if(tabName==='settings') document.querySelectorAll('#settings details').forEach(e=>e.open=true);
        if(tabName==='learning43') document.querySelectorAll('#learning43 details').forEach(e=>e.open=true);
        if(tabName==='knowledge') document.querySelectorAll('#knowledge details').forEach(e=>e.open=true);
        scrollTo(0,0);
    }""", tab)


with sync_playwright() as pw:
    browser = pw.chromium.launch(channel=os.getenv('BROWSER_CHANNEL', 'chrome'))
    errors = []
    page = browser.new_page(locale='nl-NL', timezone_id='Europe/Amsterdam',
                            viewport={'width': 393, 'height': 852}, reduced_motion='reduce', has_touch=True)
    page.on('pageerror', lambda error: errors.append(str(error)))
    page.clock.set_fixed_time('2026-12-06T17:00:00Z')
    page.goto(URL)
    assert page.evaluate('prefs.language') == 'nl'
    assert page.locator('#onboardLang42').input_value() == 'nl'
    check(page, 'Dutch onboarding')
    assert page.get_by_role('dialog', name='Welkom bij Chanukkia Live').is_visible()
    page.locator('#onboardSkip42').click()
    page.evaluate("""() => {
        forcePractice470=true;prefs.locationConfirmed470=true;prefs.muted=true;
        prefs.formats=['hebrew','translit','translation'];prefs.manual44=false;night=3;render();
    }""")
    order = page.evaluate('seq().slice()')
    count = 0
    for language in LANGUAGES:
        page.evaluate('value=>{prefs.language=value;render()}', language)
        assert page.evaluate('document.documentElement.lang') == language
        assert page.evaluate('document.documentElement.dir') == ('rtl' if language == 'he' else 'ltr')
        assert page.evaluate('seq()') == order
        assert page.locator('#stage').get_attribute('dir') == 'ltr'
        for width, height in VIEWPORTS:
            page.set_viewport_size({'width':width,'height':height})
            for size in (1, 2):
                page.evaluate("""factor=>{
                    document.documentElement.style.fontSize=(factor*100)+'%';
                    document.documentElement.toggleAttribute('data-large-text',factor===2);
                }""", size)
                for tab in TABS:
                    view(page, tab)
                    check(page, (language, width, height, size, tab))
                    count += 1
                page.evaluate("musicLaunch46.click()")
                check(page, (language, width, height, size, 'music'))
                page.evaluate("md46.close()")
                page.evaluate("openOnboard()")
                check(page, (language, width, height, size, 'onboarding'))
                page.evaluate("closeOnboard()")
    page.set_viewport_size({'width':320,'height':740})
    page.evaluate("prefs.language='nl';render()")
    for language in ('nl','he'):
        page.evaluate('value=>{prefs.language=value;render()}', language)
        for tab in TABS:
            view(page, tab)
            assert page.evaluate(PSEUDO) > 40
            check(page, (language, tab, '40% longer at 200% text'))
            if (language, tab) in (('nl','settings'),('he','learning43')):
                capture(page, f'{language}-{tab}-320dp-200-long')
            page.evaluate("restorePseudo()")
        page.evaluate("musicLaunch46.click()")
        page.evaluate(PSEUDO)
        check(page, (language, 'music', '40% longer at 200% text'))
        if language == 'nl':
            capture(page, 'nl-dialog-320dp-200-long')
        page.evaluate("restorePseudo();md46.close()")
    page.evaluate("prefs.language='he';render();tab('ritual')")
    page.locator('#tab-ritual').focus()
    page.keyboard.press('ArrowLeft')
    assert page.locator('#tab-learning43').get_attribute('aria-selected') == 'true'
    assert page.locator('#tab-learning43').evaluate('e=>e===document.activeElement')
    view(page, 'learning43')
    assert page.locator('#learningPrayers43 p.hebrew').first.get_attribute('lang') == 'he'
    page.locator('#learningPrayers43 p.hebrew').first.evaluate("n=>n.closest('.bracha').scrollIntoView({block:'start'})")
    capture(page, 'he-learning-320dp-200')
    assert '\u05b8' in page.locator('#learningPrayers43 p.hebrew').first.inner_text()
    page.evaluate("prefs.language='nl';render()")
    view(page, 'settings')
    assert page.get_by_role('switch', name='Energiezuinige animatie').is_visible()
    assert page.get_by_role('combobox', name='Kleurenschema').is_visible()
    assert page.locator('#language').locator('option[value="nl"]').count() == 1
    capture(page, 'nl-settings-320dp-200')
    page.evaluate("prefs.language='he';render()")
    page.set_viewport_size({'width': 852, 'height': 393})
    page.wait_for_function("adaptive.matches && $('ritual').getBoundingClientRect().width>0")
    assert page.locator('header').is_hidden()
    assert page.evaluate('seq()') == order
    check(page, 'compact landscape')
    capture(page, 'he-compact-landscape')
    page.evaluate("reflection470(true)")
    page.touchscreen.tap(420, 190)
    page.wait_for_function("exit470.classList.contains('revealed472')")
    page.locator('#exit470').tap()
    assert page.evaluate('!reflectionActive472 && !state()')
    page.set_viewport_size({'width':1024,'height':640})
    page.wait_for_function('!adaptive.matches')
    view(page, 'settings')
    check(page, 'expanded landscape')
    capture(page, 'he-tablet-landscape-200')
    assert not errors, errors
    print(f'Adaptive OK: {count} tab layouts, {len(LANGUAGES)} locales, dialogs, reflow, RTL, 40% longer text and 200% text.')
    browser.close()
