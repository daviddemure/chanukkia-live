package de.chanukkia;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Insets;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.window.OnBackInvokedDispatcher;

import java.io.IOException;

public final class MainActivity extends Activity {
    private WebView page;
    private static final String BACK = """
        (() => {
          if (typeof reflection470 !== 'function') return false;
          if (reflectionActive472) reflection470(false);
          else if (!onboarding.hidden) closeOnboard();
          else if (active43 !== 'ritual') tab('ritual');
          else return false;
          return true;
        })()
        """;

    @Override @SuppressLint("SetJavaScriptEnabled")
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        page = new WebView(this);
        page.setBackgroundColor(Color.rgb(21, 20, 23));
        page.setKeepScreenOn(true);
        WebSettings settings = page.getSettings();
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setBlockNetworkLoads(true);
        settings.setGeolocationEnabled(false);
        settings.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptEnabled(true);
        page.setWebViewClient(new OfflineClient());
        android.widget.FrameLayout content = new android.widget.FrameLayout(this);
        content.addView(page);
        setContentView(content);
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setDecorFitsSystemWindows(false);
            content.setOnApplyWindowInsetsListener((view, insets) -> {
                Insets safe = insets.getInsets(WindowInsets.Type.systemBars()
                        | WindowInsets.Type.displayCutout() | WindowInsets.Type.ime());
                view.setPadding(safe.left, safe.top, safe.right, safe.bottom);
                return WindowInsets.CONSUMED;
            });
        }
        if (Build.VERSION.SDK_INT >= 33) {
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(
                    OnBackInvokedDispatcher.PRIORITY_DEFAULT, this::navigateBack);
        }
        refreshBars();
        page.loadUrl(LocalAssets.HOME);
    }

    private final class OfflineClient extends WebViewClient {
        @Override public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
            String url = request.getUrl().toString();
            String mime = LocalAssets.mime(url);
            if (mime != null && "GET".equals(request.getMethod())) {
                try {
                    String file = url.substring(LocalAssets.ORIGIN.length());
                    return new WebResourceResponse(mime, "text/html".equals(mime) ? "UTF-8" : null,
                            getAssets().open(file));
                } catch (IOException ignored) {
                    // A missing file must never trigger a network fallback.
                }
            }
            return new WebResourceResponse("text/plain", "UTF-8", 404, "Not Found", null, null);
        }

        @Override public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            Uri uri = request.getUrl();
            if (request.isForMainFrame() && request.hasGesture() && LocalAssets.externalLink(uri.toString())) {
                try {
                    startActivity(new Intent(Intent.ACTION_VIEW, uri).addCategory(Intent.CATEGORY_BROWSABLE));
                } catch (ActivityNotFoundException ignored) {
                    // No external browser installed.
                }
            }
            return true;
        }
    }

    private void navigateBack() {
        page.evaluateJavascript(BACK, handled -> {
            if (!"true".equals(handled) && !isFinishing()) finish();
        });
    }

    // API 24-32 fallback only. API 33+ registers OnBackInvokedDispatcher in onCreate.
    @SuppressLint("GestureBackNavigation")
    @SuppressWarnings("deprecation")
    @Override public void onBackPressed() {
        navigateBack();
    }

    @SuppressWarnings("deprecation")
    private void refreshBars() {
        boolean wide = getResources().getConfiguration().orientation == Configuration.ORIENTATION_LANDSCAPE;
        if (Build.VERSION.SDK_INT >= 30) {
            WindowInsetsController controller = getWindow().getInsetsController();
            if (controller == null) return;
            controller.setSystemBarsBehavior(WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
            if (wide) controller.hide(WindowInsets.Type.systemBars());
            else controller.show(WindowInsets.Type.systemBars());
        } else {
            getWindow().getDecorView().setSystemUiVisibility(wide
                    ? View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY | View.SYSTEM_UI_FLAG_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION : View.SYSTEM_UI_FLAG_VISIBLE);
        }
    }

    @Override public void onConfigurationChanged(Configuration config) {
        super.onConfigurationChanged(config);
        refreshBars();
    }

    @Override public void onWindowFocusChanged(boolean focused) {
        super.onWindowFocusChanged(focused);
        if (focused && page != null) refreshBars();
    }

    @Override protected void onPause() {
        page.evaluateJavascript("if(typeof stopPrayer==='function'){stopPrayer();stop()}", null);
        page.onPause();
        page.setKeepScreenOn(false);
        super.onPause();
    }

    @Override protected void onResume() {
        super.onResume();
        page.onResume();
        page.setKeepScreenOn(true);
        refreshBars();
    }

    @Override protected void onDestroy() {
        ((android.view.ViewGroup) page.getParent()).removeView(page);
        page.destroy();
        super.onDestroy();
    }
}
