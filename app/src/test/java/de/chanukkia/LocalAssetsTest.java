package de.chanukkia;

import static org.junit.Assert.*;
import org.junit.Test;

public class LocalAssetsTest {
    @Test public void servesBundledMedia() {
        assertEquals("text/html", LocalAssets.mime(LocalAssets.HOME));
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
