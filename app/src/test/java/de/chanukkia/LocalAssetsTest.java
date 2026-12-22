package de.chanukkia;

import static org.junit.Assert.*;
import org.junit.Test;

public class LocalAssetsTest {
    @Test public void servesBundledAssets() {
        assertEquals("text/html", LocalAssets.mime(LocalAssets.HOME));
        assertEquals("text/css", LocalAssets.mime(LocalAssets.ORIGIN + "design-tokens.css"));
        assertEquals("text/css", LocalAssets.mime(LocalAssets.ORIGIN + "ui.css"));
        assertEquals("text/javascript", LocalAssets.mime(LocalAssets.ORIGIN + "appearance.js"));
        assertEquals("text/css", LocalAssets.mime(LocalAssets.ORIGIN + "components.css"));
        assertEquals("text/javascript", LocalAssets.mime(LocalAssets.ORIGIN + "components.js"));
        assertEquals("text/css", LocalAssets.mime(LocalAssets.ORIGIN + "adaptive.css"));
        assertEquals("text/javascript", LocalAssets.mime(LocalAssets.ORIGIN + "adaptive.js"));
        assertEquals("text/javascript", LocalAssets.mime(LocalAssets.ORIGIN + "localization.js"));
        assertNull(LocalAssets.mime(LocalAssets.SHARE_CARD));
        assertEquals("audio/wav", LocalAssets.mime(LocalAssets.ORIGIN + "hanerot-halalu.wav"));
        assertEquals("audio/mp4", LocalAssets.mime(LocalAssets.ORIGIN + "maoz-tzur.m4a"));
    }

    @Test public void deniesUnlistedRequests() {
        for (String url : new String[]{"file:///android_asset/index.html", "content://test",
                "https://example.org/index.html", LocalAssets.ORIGIN + "../index.html",
                LocalAssets.ORIGIN + "%2e%2e/index.html", LocalAssets.HOME + "?extra"}) {
            assertNull(url, LocalAssets.mime(url));
        }
    }

    @Test public void onlyExactAttributionLinks() {
        String license = "https://creativecommons.org/licenses/by/4.0/";
        assertTrue(LocalAssets.externalLink(license));
        assertTrue(LocalAssets.externalLink("https://creativecommons.org/publicdomain/zero/1.0/"));
        assertTrue(LocalAssets.externalLink("https://commons.wikimedia.org/wiki/File:IdelsohnTunes.jpg"));
        assertFalse(LocalAssets.externalLink(license + "?redirect=example"));
        assertFalse(LocalAssets.externalLink("javascript:alert(1)"));
    }
}
