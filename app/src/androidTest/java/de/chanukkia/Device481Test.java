package de.chanukkia;

import static org.junit.Assert.*;
import static org.junit.Assume.assumeTrue;

import android.content.pm.ActivityInfo;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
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
import org.junit.Test;
import org.junit.runner.RunWith;

import java.io.File;
import java.io.FileOutputStream;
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
        assumeTrue(mode.equals("quick") || mode.equals("burn") || mode.equals("media") || mode.equals("performance"));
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
        touch();
        waitUntil("exit470.classList.contains('revealed472')");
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
