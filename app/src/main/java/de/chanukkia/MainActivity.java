package de.chanukkia;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Insets;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.window.OnBackInvokedDispatcher;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONTokener;

import java.io.IOException;
import java.util.Locale;

public final class MainActivity extends Activity {
    private WebView page;
    private boolean shareCardPending;
    private static final String PNG_PREFIX = "data:image/png;base64,";
    private static final int MAX_CARD_BASE64_LENGTH = 4 * 1024 * 1024;
    private static final String BACK = """
        (() => {
          if (typeof reflection470 !== 'function') return false;
          if (reflectionActive472) reflection470(false);
          else if (md46.open) md46.close();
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
        page.setBackgroundColor(getColor(R.color.app_shell_surface));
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

    private static boolean compactLandscape(Configuration configuration) {
        return configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
                && configuration.screenHeightDp < 600;
    }

    private void updateWebLayout() {
        Configuration configuration = getResources().getConfiguration();
        page.evaluateJavascript("if (typeof window.updateAndroidLayout === 'function') "
                + "window.updateAndroidLayout(" + compactLandscape(configuration)
                + "," + configuration.fontScale + ");", null);
    }

    private void updateWebAppearance() {
        boolean night = (getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK)
                == Configuration.UI_MODE_NIGHT_YES;
        String light = "null";
        String dark = "null";
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            try {
                light = accentPalette(android.R.color.system_accent1_600,
                        android.R.color.system_accent1_0, android.R.color.system_accent1_100,
                        android.R.color.system_accent1_900);
                dark = accentPalette(android.R.color.system_accent1_200,
                        android.R.color.system_accent1_800, android.R.color.system_accent1_700,
                        android.R.color.system_accent1_100);
            } catch (Resources.NotFoundException ignored) {
                light = "null";
                dark = "null";
            }
        }
        page.evaluateJavascript("if (typeof window.updateAndroidAppearance === 'function') "
                + "window.updateAndroidAppearance(" + night + "," + light + "," + dark + ");", null);
    }

    private String accentPalette(int... resources) {
        JSONArray palette = new JSONArray();
        for (int id : resources) {
            palette.put(String.format(Locale.ROOT, "#%06x", getColor(id) & 0xFFFFFF));
        }
        return palette.toString();
    }

    private final class OfflineClient extends WebViewClient {
        @Override public void onPageFinished(WebView view, String url) {
            if (LocalAssets.HOME.equals(url)) {
                updateWebAppearance();
                updateWebLayout();
                page.evaluateJavascript("window.enableNativeCardSharing?.()", null);
            }
        }

        @Override public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
            String url = request.getUrl().toString();
            String mime = LocalAssets.mime(url);
            if (mime != null && "GET".equals(request.getMethod())) {
                try {
                    String file = url.substring(LocalAssets.ORIGIN.length());
                    return new WebResourceResponse(mime, mime.startsWith("audio/") ? null : "UTF-8",
                            getAssets().open(file));
                } catch (IOException ignored) {
                    // A missing file must never trigger a network fallback.
                }
            }
            return new WebResourceResponse("text/plain", "UTF-8", 404, "Not Found", null, null);
        }

        @Override public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            Uri uri = request.getUrl();
            if (LocalAssets.SHARE_CARD.equals(uri.toString())) {
                if (request.isForMainFrame() && request.hasGesture() && LocalAssets.HOME.equals(view.getUrl())) {
                    shareGreetingCard();
                }
                return true;
            }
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

    private void shareGreetingCard() {
        if (shareCardPending) return;
        shareCardPending = true;
        page.evaluateJavascript("document.getElementById('cardPreview42')?.getAttribute('src')", result -> {
            shareCardPending = false;
            if (isFinishing() || isDestroyed()) return;
            try {
                Object value = new JSONTokener(result == null ? "null" : result).nextValue();
                if (!(value instanceof String data) || !data.startsWith(PNG_PREFIX)
                        || data.length() > MAX_CARD_BASE64_LENGTH) {
                    throw new IOException("Invalid greeting card");
                }
                byte[] png = Base64.decode(data.substring(PNG_PREFIX.length()), Base64.NO_WRAP);
                if (png.length < 8 || png[0] != (byte) 137 || png[1] != 'P'
                        || png[2] != 'N' || png[3] != 'G') {
                    throw new IOException("Invalid PNG signature");
                }
                Uri image = GreetingCardProvider.store(this, png);
                Intent share = new Intent(Intent.ACTION_SEND).setType("image/png");
                share.putExtra(Intent.EXTRA_STREAM, image);
                share.setClipData(ClipData.newUri(getContentResolver(), "Chanukkia Live", image));
                share.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                startActivity(Intent.createChooser(share, null));
            } catch (JSONException | IOException | IllegalArgumentException | ActivityNotFoundException error) {
                page.evaluateJavascript("window.onCardShareError?.()", null);
            }
        });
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
        boolean wide = compactLandscape(getResources().getConfiguration());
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
        updateWebLayout();
        updateWebAppearance();
    }

    @Override public void onWindowFocusChanged(boolean focused) {
        super.onWindowFocusChanged(focused);
        if (focused && page != null) {
            refreshBars();
            updateWebAppearance();
        }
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
        updateWebLayout();
        page.setKeepScreenOn(true);
        refreshBars();
        updateWebAppearance();
    }

    @Override protected void onDestroy() {
        ((android.view.ViewGroup) page.getParent()).removeView(page);
        page.destroy();
        super.onDestroy();
    }
}
