package de.chanukkia;

final class LocalAssets {
    static final String ORIGIN = "https://appassets.androidplatform.net/assets/";
    static final String HOME = ORIGIN + "index.html";
    static final String SHARE_CARD = ORIGIN + "share-card";

    private LocalAssets() {}

    static String mime(String url) {
        if (!url.startsWith(ORIGIN)) return null;
        return switch (url.substring(ORIGIN.length())) {
            case "index.html" -> "text/html";
            case "design-tokens.css", "ui.css", "components.css", "adaptive.css" -> "text/css";
            case "appearance.js", "components.js", "localization.js", "adaptive.js" -> "text/javascript";
            case "bracha-1.wav", "bracha-2.wav", "bracha-3.wav", "hanerot-halalu.wav" -> "audio/wav";
            case "light-meditation.m4a", "maoz-ambient.m4a", "maoz-tzur.m4a" -> "audio/mp4";
            default -> null;
        };
    }

    static boolean externalLink(String url) {
        return "https://huggingface.co/thewh1teagle/piper-he-noa".equals(url)
            || "https://creativecommons.org/licenses/by/4.0/".equals(url)
            || "https://creativecommons.org/publicdomain/zero/1.0/".equals(url)
            || "https://commons.wikimedia.org/wiki/File:IdelsohnTunes.jpg".equals(url);
    }
}
