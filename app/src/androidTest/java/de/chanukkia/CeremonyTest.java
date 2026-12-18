package de.chanukkia;

import static org.junit.Assert.*;
import android.content.pm.ActivityInfo;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class CeremonyTest {
    private static String evaluate(MainActivity app, String expression) throws Exception {
        LinkedBlockingQueue<String> result = new LinkedBlockingQueue<>();
        app.runOnUiThread(() -> {
            ViewGroup root = app.findViewById(android.R.id.content);
            WebView web = (WebView) ((ViewGroup) root.getChildAt(0)).getChildAt(0);
            assertFalse(web.getSettings().getAllowFileAccess());
            assertFalse(web.getSettings().getAllowContentAccess());
            assertTrue(web.getSettings().getBlockNetworkLoads());
            web.evaluateJavascript(expression, result::offer);
        });
        String value = result.poll(20, TimeUnit.SECONDS);
        assertNotNull(expression, value);
        return value;
    }

    private static void waitFor(MainActivity app, String condition) throws Exception {
        android.util.Log.i("CeremonyTest", condition);
        long end = android.os.SystemClock.elapsedRealtime() + 45000;
        while (android.os.SystemClock.elapsedRealtime() < end) {
            if ("true".equals(evaluate(app, condition))) return;
            Thread.sleep(250);
        }
        fail(condition + " / " + evaluate(app, "[location.href,document.body.innerText.slice(0,120)]"));
    }

    @Test public void offlinePracticeRotationBackAndAudio() throws Exception {
        try (ActivityScenario<MainActivity> scenario = ActivityScenario.launch(MainActivity.class)) {
            // Animated WebViews may never give ActivityScenario another idle frame.
            MainActivity[] instance = new MainActivity[1];
            scenario.onActivity(a -> instance[0] = a);
            MainActivity app = instance[0];
            waitFor(app, "typeof reflection470==='function' && document.querySelectorAll('.candle').length===9");
            evaluate(app, "if(!onboarding.hidden)closeOnboard();forcePractice470=true;night=8;"
                    + "window.testPrefs=JSON.stringify(prefs);prefs.muted=true;prefs.guided=false;prefs.manual44=false;render();"
                    + "for(let i=0;i<9;i++)light();reflection470(true)");
            waitFor(app, "state()===9 && reflectionActive472 && !localStorage['chanlive.records'].includes('practice')");
            app.runOnUiThread(() -> app.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE));
            waitFor(app, "innerWidth>innerHeight && state()===9 && reflectionActive472");
            app.runOnUiThread(app::onBackPressed);
            waitFor(app, "!reflectionActive472 && state()===9");
            app.runOnUiThread(() -> app.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT));
            waitFor(app, "innerHeight>innerWidth && state()===9");
            evaluate(app, "tab('learning43');practice.preload='auto';togglePrayer462('learn:post',true)");
            waitFor(app, "practice.duration>1 || practice.error!==null");
            assertEquals("true", evaluate(app, "practice.error===null && practice.duration>1"));
            evaluate(app, "stopPrayer();prefs=JSON.parse(window.testPrefs);persist();tab('ritual')");
        }
    }
}
