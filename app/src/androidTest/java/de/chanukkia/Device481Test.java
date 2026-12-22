package de.chanukkia;

import static org.junit.Assert.*;
import static org.junit.Assume.assumeTrue;

import android.app.UiAutomation;
import android.content.pm.ActivityInfo;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.PixelCopy;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.test.runner.lifecycle.ActivityLifecycleMonitorRegistry;
import androidx.test.runner.lifecycle.ActivityLifecycleCallback;
import androidx.test.runner.lifecycle.Stage;
import android.content.Intent;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;
import org.json.JSONArray;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/** Opt-in test on a dedicated, freshly installed debug build. No system UI input. */
@RunWith(AndroidJUnit4.class)
public class Device481Test {
    private MainActivity app;
    private WebView page;

    private void report(String text) {
        Bundle b = new Bundle();
        b.putString("stream", "\nQA481 " + text + "\n");
        InstrumentationRegistry.getInstrumentation().sendStatus(2, b);
    }

    private String js(String script) throws Exception {
        LinkedBlockingQueue<String> response = new LinkedBlockingQueue<>();
        app.runOnUiThread(() -> page.evaluateJavascript(script, response::offer));
        String value = response.poll(25, TimeUnit.SECONDS);
        assertNotNull("WebView timeout", value);
        return value;
    }

    private void waitUntil(String condition) throws Exception {
        long end = SystemClock.elapsedRealtime() + 18000;
        while (SystemClock.elapsedRealtime() < end) {
            if ("true".equals(js(condition))) return;
            Thread.sleep(200);
        }
        fail(condition + " / " + js("[document.readyState,document.hidden,innerWidth,innerHeight]"));
    }

    private void check(String name, String code) throws Exception {
        String result = js("(()=>{" + code + "})()");
        report(name + " " + result);
        assertEquals(name, "true", result);
    }

    private void capture(String label) throws Exception {
        if (android.os.Build.VERSION.SDK_INT < 26) return;
        Thread.sleep(500);
        LinkedBlockingQueue<Bitmap> frames = new LinkedBlockingQueue<>();
        app.runOnUiThread(() -> {
            if (!app.hasWindowFocus()) return;
            android.view.View view = app.getWindow().getDecorView();
            Bitmap frame = Bitmap.createBitmap(view.getWidth(),view.getHeight(),Bitmap.Config.ARGB_8888);
            PixelCopy.request(app.getWindow(), frame, result -> {
                if (result == PixelCopy.SUCCESS) frames.offer(frame);
            }, new Handler(Looper.getMainLooper()));
        });
        Bitmap bitmap = frames.poll(4,TimeUnit.SECONDS);
        if (bitmap == null) { report("no capture " + label); return; }
        try (FileOutputStream stream = new FileOutputStream(new File(app.getCacheDir(),"qa481-"+label+".png"))) {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
        } finally { bitmap.recycle(); }
    }

    // Send a gesture to this WebView only. Media elements stay muted.
    private void touch() {
        app.runOnUiThread(() -> {
            long t = SystemClock.uptimeMillis();
            for (int action : new int[]{MotionEvent.ACTION_DOWN, MotionEvent.ACTION_UP}) {
                MotionEvent e = MotionEvent.obtain(t,SystemClock.uptimeMillis(),action,
                        page.getWidth() / 2f, page.getHeight() / 2f,0);
                page.dispatchTouchEvent(e);
                e.recycle();
            }
        });
    }

    @Test public void deviceChecks() throws Exception {
        String mode = InstrumentationRegistry.getArguments().getString("mode","");
        assumeTrue(mode.equals("adaptive") || mode.equals("components") || mode.equals("appearance") || mode.equals("quick") || mode.equals("burn") || mode.equals("media") || mode.equals("performance"));
        var instrumentation = InstrumentationRegistry.getInstrumentation();
        var context = instrumentation.getTargetContext();
        LinkedBlockingQueue<MainActivity> launched = new LinkedBlockingQueue<>(1);
        ActivityLifecycleCallback callback = (activity, stage) -> {
            if (stage == Stage.RESUMED && activity instanceof MainActivity main) launched.offer(main);
        };
        var monitor = ActivityLifecycleMonitorRegistry.getInstance();
        new Handler(Looper.getMainLooper()).post(() -> {
            monitor.addLifecycleCallback(callback);
            context.startActivity(new Intent(context, MainActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
        });
        try {
            app = launched.poll(20, TimeUnit.SECONDS);
            assertNotNull("Activity launch timed out", app);
            app.runOnUiThread(() -> {
                ViewGroup content = app.findViewById(android.R.id.content);
                page = (WebView)((ViewGroup)content.getChildAt(0)).getChildAt(0);
                assertTrue(page.getSettings().getBlockNetworkLoads());
                assertFalse(page.getSettings().getAllowContentAccess());
                assertFalse(page.getSettings().getAllowFileAccess());
            });
            app.runOnUiThread(() -> app.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT));
            waitUntil("typeof reflection470==='function' && innerHeight>innerWidth && !document.hidden");
            report("viewport " + js("[innerWidth,innerHeight,devicePixelRatio,document.documentElement.lang]"));
            // Never replace a user's archive. Only use the designated fresh test install.
            if (mode.equals("quick")) {
                check("empty archive", "return !Object.keys(records).length && !Object.keys(sessions).some(k=>sessions[k].times && Object.keys(sessions[k].times).length)");
            }
            String snapshot = js("JSON.stringify(Object.entries(localStorage))");
            js("window.qa481Archive=localStorage.getItem('chanlive.records')");
            try {
                js("if(!onboarding.hidden)$('onboardSkip42').click();forcePractice470=true;"
                        + "prefs.muted=true;prefs.haptic470=false;audio.muted=practice.muted=true;prefs.guided=false;"
                        + "prefs.manual44=false;prefs.eco470=false;tab('ritual');render()");
                switch (mode) {
                    case "quick" -> functional();
                    case "appearance" -> appearance();
                    case "components" -> components();
                    case "adaptive" -> adaptiveLayout();
                    case "media" -> media();
                    case "performance" -> performance();
                    case "burn" -> burn();
                }
            } finally {
                js("stopPrayer();stop();const base481=new Map(JSON.parse("+snapshot+"));"
                        + "records=JSON.parse(base481.get('chanlive.records')||'{}');"
                        + "sessions=JSON.parse(base481.get('chanlive.sessions')||'{}');"
                        + "const oldPrefs481=base481.get('chanlive.prefs');if(oldPrefs481)prefs=JSON.parse(oldPrefs481);"
                        + "for(const k of ['chanlive.records','chanlive.prefs','chanlive.sessions'])localStorage.removeItem(k);"
                        + "for(const [k,v] of base481)localStorage.setItem(k,v)");
            }
        } finally {
            new Handler(Looper.getMainLooper()).post(() -> {
                monitor.removeLifecycleCallback(callback);
                if (app != null) app.finish();
            });
        }
    }
    private void tapControl(String id) throws Exception {
        JSONArray xy = new JSONArray(js("""
            (()=>{const target=$('%s');
              target.scrollIntoView({block:'center'});
              const r=target.getBoundingClientRect();
              return [(r.left+r.width/2)*devicePixelRatio,(r.top+r.height/2)*devicePixelRatio];
            })()
            """.formatted(id)));
        float x = (float) xy.getDouble(0);
        float y = (float) xy.getDouble(1);
        app.runOnUiThread(() -> {
            long down = SystemClock.uptimeMillis();
            for (int action : new int[]{MotionEvent.ACTION_DOWN, MotionEvent.ACTION_UP}) {
                MotionEvent event = MotionEvent.obtain(down, SystemClock.uptimeMillis(), action, x, y, 0);
                page.dispatchTouchEvent(event);
                event.recycle();
            }
        });
    }

    private void components() throws Exception {
        check("component geometry and non-overlapping header targets", """
            window.boxForTest=element=>{
                const r=element.getBoundingClientRect(),p=getComputedStyle(element,'::before');
                return [r.width,r.height,parseFloat(p.width),parseFloat(p.height)];
            };
            const first=$('musicLaunch46'), second=$('tab-settings');
            const a=first.getBoundingClientRect(), b=second.getBoundingClientRect();
            const icon=first.querySelector('svg').getBoundingClientRect();
            return [first,second].every(el=>String(boxForTest(el))==='48,48,40,40') &&
                (a.right<=b.left || b.right<=a.left) && icon.width===20 && icon.height===20 &&
                Math.abs(icon.left+10-(a.left+24))<=1 &&
                boxForTest($('next'))[1]>=48 && $('reset').getAttribute('aria-label').length>0;
            """);
        js("tab('learning43');$('otherPrayersTitle43').parentElement.open=true;practice.muted=true");
        check("HaNerot Halalu beside the heading", """
            window.postBoundsForTest=String(boxForTest($('learnPost43')));
            return $('learnPost43').previousElementSibling.matches('h3') &&
                postBoundsForTest==='48,48,40,40';
            """);
        tapControl("learnPost43");
        waitUntil("!practice.paused && practice.currentTime>0 && $('learnPost43').dataset.icon==='square'");
        check("prayer stop uses the same bounds", "return String(boxForTest($('learnPost43')))===postBoundsForTest");
        tapControl("learnPost43");
        waitUntil("practice.paused && $('learnPost43').dataset.icon==='play'");
        js("$('musicLaunch46').click();audio.muted=true");
        tapControl("music");
        waitUntil("!audio.paused && audio.currentTime>0 && $('music').dataset.icon==='square'");
        check("music stop uses the same bounds", "return String(boxForTest($('music')))==='48,48,40,40'");
        tapControl("music");
        waitUntil("audio.paused && $('music').dataset.icon==='play'");
        app.runOnUiThread(app::onBackPressed);
        waitUntil("!$('musicDialog46').open && active43==='learning43'");
        js("tab('calendar43');$('card42').click()");
        waitUntil("!$('cardPreview42').hidden && !$('cardShare42').hidden");
        UiAutomation automation = InstrumentationRegistry.getInstrumentation()
                .getUiAutomation(UiAutomation.FLAG_DONT_SUPPRESS_ACCESSIBILITY_SERVICES);
        tapControl("cardShare42");
        try {
            long deadline=SystemClock.elapsedRealtime()+15000;
            boolean chooser=false;
            do {
                chooser=chooserVisible(automation);
                if (chooser) break;
                Thread.sleep(300);
            } while (SystemClock.elapsedRealtime()<deadline);
            assertTrue("Android chooser did not open",chooser);
            File[] images=new File(app.getCacheDir(),"shared-greeting-cards").listFiles();
            assertNotNull("No generated PNG for Android sharing",images);
            assertTrue("No generated PNG for Android sharing",images.length>0);
            File newest=images[0];
            for (File image : images) if (image.lastModified()>newest.lastModified()) newest=image;
            try (var stream=new java.io.FileInputStream(newest)) {
                byte[] signature=new byte[4];
                assertEquals(4,stream.read(signature));
                assertArrayEquals(new byte[]{(byte)137,80,78,71},signature);
            }
        } finally {
            if (chooserVisible(automation)) {
                try (var result=new ParcelFileDescriptor.AutoCloseInputStream(
                        automation.executeShellCommand("input keyevent KEYCODE_BACK"))) {
                    result.read();
                }
            }
        }
        report("Android chooser opened for generated PNG; no recipient chosen");
    }

    private static boolean chooserVisible(UiAutomation automation) throws Exception {
        try (var output = new ParcelFileDescriptor.AutoCloseInputStream(
                automation.executeShellCommand("dumpsys activity activities"));
             var lines = new BufferedReader(new InputStreamReader(output, StandardCharsets.UTF_8))) {
            return lines.lines().anyMatch(line ->
                    line.contains("ResumedActivity") && line.contains("ChooserActivity"));
        }
    }

    private void adaptiveLayout() throws Exception {
        float fontScale=app.getResources().getConfiguration().fontScale;
        assertTrue("Use the dedicated emulator with font_scale 2.0",fontScale>=1.9f);
        java.util.concurrent.atomic.AtomicInteger zoom=new java.util.concurrent.atomic.AtomicInteger();
        InstrumentationRegistry.getInstrumentation().runOnMainSync(
                ()->zoom.set(page.getSettings().getTextZoom()));
        assertTrue("WebView did not pick up system font size: "+zoom.get(),zoom.get()>=190);
        waitUntil("document.documentElement.hasAttribute('data-large-text')");
        if (android.os.Build.VERSION.SDK_INT >= 30) {
            InstrumentationRegistry.getInstrumentation().runOnMainSync(()->{
                ViewGroup content=app.findViewById(android.R.id.content);
                ViewGroup safeFrame=(ViewGroup)content.getChildAt(0);
                android.view.WindowInsets insets=app.getWindow().getDecorView().getRootWindowInsets();
                assertNotNull(insets);
                android.graphics.Insets safe=insets.getInsets(android.view.WindowInsets.Type.systemBars()
                        | android.view.WindowInsets.Type.displayCutout());
                assertNotNull("Enable the dedicated emulator's cutout overlay for this check",insets.getDisplayCutout());
                assertTrue(safeFrame.getPaddingTop()>=safe.top && safeFrame.getPaddingLeft()>=safe.left
                        && safeFrame.getPaddingRight()>=safe.right && safeFrame.getPaddingBottom()>=safe.bottom);
            });
        }

        check("seven languages reflow at Android system text size", """
            window.orderBeforeAdaptive=String(seq());
            for(const language of localization.supported){
              prefs.language=language;render();
              if(document.documentElement.lang!==language ||
                 (document.documentElement.dir==='rtl')!==(language==='he'))return false;
              for(const name of [...tabs43,'settings']){
                tab(name);
                if(document.documentElement.scrollWidth>innerWidth+1)return false;
              }
            }
            tab('settings');
            const r=$('theme').getBoundingClientRect();
            const field=$('theme').closest('.select-field');
            return r.width>=48&&r.height>=48&&field.querySelector('.select-value').textContent.length>0;
            """);
        check("Hebrew focus order and candle sequence", """
            prefs.language='he';render();tab('ritual');
            $('tab-ritual').focus();
            $('tab-ritual').dispatchEvent(new KeyboardEvent('keydown',{key:'ArrowLeft',bubbles:true}));
            return document.activeElement.id==='tab-learning43'
                && $('stage').dir==='ltr' && String(seq())===orderBeforeAdaptive
                && !!$('learningPrayers43').querySelector('p[lang=he][dir=rtl]');
            """);
        app.runOnUiThread(() -> app.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE));
        waitUntil("innerWidth>innerHeight && adaptive.matches && getComputedStyle(document.querySelector('header')).display==='none'");
        check("compact landscape preserves the scene and order", """
            const stage=$('stage').getBoundingClientRect();
            return Math.abs(stage.width-innerWidth)<2 && Math.abs(stage.height-innerHeight)<2
                && String(seq())===orderBeforeAdaptive && document.documentElement.scrollWidth<=innerWidth+1;
            """);
        app.runOnUiThread(() -> app.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT));
        waitUntil("innerHeight>innerWidth && !adaptive.matches");
        report("Android text zoom " + zoom.get() + "%; portrait and compact landscape OK");
    }

    private void appearance() throws Exception {
        boolean platformDark = (app.getResources().getConfiguration().uiMode
                & android.content.res.Configuration.UI_MODE_NIGHT_MASK)
                == android.content.res.Configuration.UI_MODE_NIGHT_YES;
        boolean supportsDynamicColor = android.os.Build.VERSION.SDK_INT >= 31;
        js("""
            window.changeAppearanceForTest=(id,value)=>{
              $(id).value=value;
              $(id).dispatchEvent(new Event('change'));
            };
            tab('settings');
            changeAppearanceForTest('theme','system');
            changeAppearanceForTest('accent','system');
            """);
        waitUntil("document.documentElement.dataset.palette==='" + (platformDark ? "dark" : "light")
                + "' && $('accentFallback').hidden===" + supportsDynamicColor);
        check("native system colors", """
            const root=document.documentElement;
            const initial=root.style.getPropertyValue('--primary');
            changeAppearanceForTest('theme','light');
            const light=root.style.getPropertyValue('--primary');
            changeAppearanceForTest('theme','dark');
            const dark=root.style.getPropertyValue('--primary');
            return %s ? !!initial && !!light && !!dark && light!==dark : !light && !dark;
            """.formatted(supportsDynamicColor));
        check("OLED and custom accent", """
            const root=document.documentElement;
            changeAppearanceForTest('theme','oled');
            changeAppearanceForTest('accent','custom');
            $('accentColor').value='#135eaa';
            $('accentColor').dispatchEvent(new Event('input'));
            return getComputedStyle(document.body).backgroundColor==='rgb(0, 0, 0)'
                && !!root.style.getPropertyValue('--primary') && prefs.accentColor==='#135eaa';
            """);
        js("location.reload()");
        waitUntil("document.readyState==='complete' && typeof appearance!=='undefined'"
                + " && document.documentElement.dataset.palette==='oled'"
                + " && $('accent').value==='custom' && $('accentColor').value==='#135eaa'");
        report("OLED and custom accent persisted across reload");
    }

    private void functional() throws Exception {
        report("initial preferences " + js("[prefs.burn,Boolean(prefs.locationConfirmed470),isPractice470()]"));
        check("practice mode", "return isPractice470()");
        js("prefs.burn=30;prefs.locationConfirmed470=false;render()");
        for (String lang : new String[]{"de","en","he","fr","es","uk"}) {
            check("language "+lang, """
                prefs.language='%s';sync42();render();
                if(document.documentElement.lang!==prefs.language ||
                    (document.documentElement.dir==='rtl')!==(prefs.language==='he'))return false;
                for(const name of [...tabs43,'settings']){
                  tab(name);
                  if($(name).hidden || document.documentElement.scrollWidth>innerWidth+1)return false;
                }
                tab('ritual');
                return document.querySelectorAll('#candles .candle[aria-label]').length===9
                """.formatted(lang));
            if (lang.equals("de") || lang.equals("uk") || lang.equals("he")) capture(lang);
        }
        check("placement and undo", """
            prefs.language='de';night=3;resetEvening();prefs.manual44=true;session().placed44=[];render();
            for(const i of [4,8,7,6]){if(missing44()!==i)return false;place44(i)}
            if(missing44()!==undefined)return false;
            light();light();$('reset').click();if(state()!==0)return false;
            $('undo42').click();return state()===2 && !Object.keys(JSON.parse(localStorage['chanlive.records'])).length
            """);
        check("location DST", """
            chooseCity('Berlin');
            const local=d=>+zonedParts(new Date(d)).hour;
            return zoneOK(prefs.zone)&&!zoneOK('Test/Invalid')&&local('2026-03-29T00:30:00Z')===1
                &&local('2026-03-29T01:30:00Z')===3 && Number.isFinite(+lighting(2026,1).at)
            """);
        check("settings search and font", """
            tab('settings');search470.value=$('prayerSize470Label').textContent;search470.oninput();
            const found=$('prayerSize470').getClientRects().length>0;search470.value='';search470.oninput();
            $('prayerSize470').value='28';$('prayerSize470').dispatchEvent(new Event('change'));
            tab('ritual');return found&&+prefs.prayerSize470===28
            """);
        js("prefs.manual44=false;prefs.guided=true;prefs.locationConfirmed470=true;forcePractice470=false;"
            + "window.RealDate481=Date;window.Date=class extends RealDate481 {"
            + "constructor(...args){if(args.length)super(...args);else super(window.clock481)}"
            + "static now(){return window.clock481}};window.clock481=Date.UTC(2026,11,4,19)");
        for(int i=1;i<=8;i++) {
            check("guided night "+i, """
                window.clock481=Date.UTC(2026,11,3+%d,19);const a=auto();year=a.year;night=a.night;render();
                if(key()!=='2026:%d'||!a.inFestival)return false;
                const expected=[4,...[8,7,6,5,3,2,1,0].slice(0,night).reverse()];
                if(String(seq())!==String(expected))return false;
                clickCandle(4);light();if(state()!==1)return false;
                $('confirmPrayer').click();
                for(const c of expected.slice(1))clickCandle(c);
                $('finishPrayer').click();return state()===night+1&&session().post
                """.formatted(i,i));
        }
        check("backup invalid and valid", """
            $('makeBackup42').click();const b=$('backup42').value;
            if(Object.keys(JSON.parse(b).records).length!==8)return false;
            $('backup42').value='{}';$('restore42').click();if(state()!==9)return false;
            records={};$('backup42').value=b;$('restore42').click();if(state()!==0)return false;
            $('restore42').click();return state()===9&&Object.keys(records).length===8
            """);
        js("window.Date=RealDate481;location.reload()");
        waitUntil("typeof reflection470==='function' && Object.keys(records).length===8 && prefs.prayerSize470===28");
        report("reload OK");
        js("forcePractice470=true;night=8;prefs.muted=true;prefs.guided=false;render();"
                +"for(let i=0;i<9;i++)light();reflection470(true)");
        waitUntil("state()===9 && reflectionActive472 && !exit470.classList.contains('revealed472')");
        app.runOnUiThread(() -> app.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE));
        waitUntil("innerWidth>innerHeight && state()===9 && reflectionActive472");
        capture("landscape");
        waitUntil("adaptive.matches && $('stage').contains(document.elementFromPoint(innerWidth/2,innerHeight/2))");
        js("""
            window.exitRevealedByTap=false;
            const revealObserver=new MutationObserver(()=>{
                if(!exit470.classList.contains('revealed472'))return;
                window.exitRevealedByTap=true;
                revealObserver.disconnect();
            });
            revealObserver.observe(exit470,{attributes:true,attributeFilter:['class']});
            """);
        tapControl("stage");
        waitUntil("window.exitRevealedByTap");
        waitUntil("!exit470.classList.contains('revealed472')");
        app.runOnUiThread(app::onBackPressed);
        waitUntil("!reflectionActive472&&state()===9");
        app.runOnUiThread(() -> app.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT));
        waitUntil("innerHeight>innerWidth && state()===9");
        capture("portrait");
        report("rotation, exit and state OK");
        js("$('card42').click()");
        waitUntil("$('cardPreview42').src.startsWith('data:image/png') && $('cardPreview42').naturalWidth>0");
        report("card preview OK");
    }
    private void media() throws Exception {
        js("reflection470(true)");
        touch();
        waitUntil("exit470.classList.contains('revealed472')");
        js("reflection470(false);tab('learning43');prefs.speed=0.5;prefs.repeat=true");
        for(String id : new String[]{"0","1","2","post"}){
            js("togglePrayer462('learn:"+id+"',true)");
            waitUntil("!practice.paused&&practice.currentTime>0.1&&practice.duration>1");
            check("prayer "+id,"const ok=practice.loop&&practice.playbackRate===0.5;stopPrayer();"
                +"return ok&&practice.paused&&practice.currentTime===0");
        }
        js("tab('ritual');togglePrayer462('ritual:0',false)");
        waitUntil("practice.playbackRate===1&&!practice.loop&&practice.currentTime>0.1");
        waitUntil("playingPrayer462===null");
        report("natural end OK");
        for(String name : new String[]{"maoz-tzur","maoz-ambient","light-meditation"}){
            js("prefs.track='"+name+".m4a';audio.src=prefs.track;prefs.muted=false;"
                + "reflection470(true);"
                + "window.addEventListener('click',()=>{reflection470(false);start()}, {once:true,capture:true})");
            touch();
            try {
                waitUntil("!audio.paused&&audio.currentTime>0.1&&audio.duration>1");
            } catch (AssertionError failure) {
                report("music diagnostics " + js("[audio.paused,audio.currentTime,audio.error?.code,audio.readyState,navigator.userActivation?.hasBeenActive]"));
                throw failure;
            }
            check("music "+name,"togglePrayer462('ritual:0',false);return audio.paused");
            js("stopPrayer()");
        }
        js("togglePrayer462('learn:post',true)");
        waitUntil("practice.currentTime>0.1");
        app.runOnUiThread(() -> app.moveTaskToBack(true));
        waitUntil("document.hidden && practice.paused && audio.paused");
        var context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        var timeout = SystemClock.elapsedRealtime() + 18000;
        while (SystemClock.elapsedRealtime() < timeout && "true".equals(js("document.hidden"))) {
            context.startActivity(new Intent(context, MainActivity.class)
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_REORDER_TO_FRONT));
            Thread.sleep(1500);
        }

        waitUntil("!document.hidden&&practice.paused&&audio.paused");
        report("pause/resume OK");
    }
    private void performance() throws Exception {
        js("night=8;render();light();reflection470(true);window.qaSensors=0;"
            + "window.addEventListener('devicemotion',e=>{if(e.accelerationIncludingGravity?.y!=null)qaSensors++})");
        for(String stage : new String[]{"one","nine","eco"}) {
            if(stage.equals("nine")) js("for(let i=0;i<8;i++)light()");
            if(stage.equals("eco")) js("prefs.eco470=true;render()");
            waitUntil("document.querySelectorAll('.candle.lit').length==="+(stage.equals("one")?1:9));
            Thread.sleep(1500);
            report("start "+stage);
            long start = SystemClock.elapsedRealtime();
            long cpu = android.os.Process.getElapsedCpuTime();
            js("""
              window.qaFrames=[];window.qaFlames=new Set();window.qaBegin=performance.now();
              function sample481(t){qaFrames.push(t);qaFlames.add($('c4').dataset.flameStrength);
                if(t-qaBegin<12000)requestAnimationFrame(sample481)}
              requestAnimationFrame(sample481)
              """);
            Thread.sleep(13000);
            long elapsed = SystemClock.elapsedRealtime()-start;
            long used = android.os.Process.getElapsedCpuTime()-cpu;
            report(stage+" windowMs="+elapsed+" mainProcessCpuMs="+used+" pssKiB="+android.os.Debug.getPss()+" "+js("""
               JSON.stringify({frames:qaFrames.length,periodMs:Math.round(qaFrames.at(-1)-qaFrames[0]),
                 flameStates:qaFlames.size,shadowLights:$('wallLighting463').dataset.lit,
                 sensorEvents:qaSensors,waxDeposits:session().wax45?.length||0,hidden:document.hidden})
               """));
            capture(stage);
        }
    }

    private void burn() throws Exception {
        js("night=8;prefs.burn=30;render();for(let i=0;i<9;i++)light();reflection470(true)");
        waitUntil("document.querySelectorAll('.candle.lit').length===9&&state()===9");
        long start=SystemClock.elapsedRealtime();
        for(int minute=0;minute<=30;minute++){
            long remaining=start+minute*60000L-SystemClock.elapsedRealtime();
            if(remaining>0)Thread.sleep(remaining);
            if(minute==30)waitUntil("allSpent442()");
            report("minute="+minute+" elapsed="+(SystemClock.elapsedRealtime()-start)
                    +" cpuMs="+android.os.Process.getElapsedCpuTime()+" pssKiB="+android.os.Debug.getPss()
                    +" "+js("[document.hidden,document.querySelectorAll('.candle.lit').length,"
                    +"$('c4').querySelector('.wax').getAttribute('transform'),$('wallLighting463').dataset.lit,"
                    +"session().wax45?.length||0]"));
            if(minute%10==0)capture("minute"+minute);
        }
        check("end","return allSpent442()&&state()===9&&localStorage.getItem('chanlive.records')===window.qa481Archive");
    }
}
