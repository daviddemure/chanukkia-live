/* WebView and standalone browser share the same appearance preferences. */
const appearance = (() => {
    const root = document.documentElement;
    const darkQuery = matchMedia('(prefers-color-scheme: dark)');
    const themes = ['system', 'light', 'dark', 'oled'];
    const hasColor = value => typeof value === 'string' && /^#[\da-f]{6}$/i.test(value);
    const presets = {
        brass:   ['#d6b477', 'Messing', 'Brass', 'פליז', 'Laiton', 'Latón', 'Латунь'],
        gold:    ['#dbab35', 'Gold', 'Gold', 'זהב', 'Or', 'Oro', 'Золото'],
        israel:  ['#3372d5', 'Israelblau', 'Israel blue', 'כחול ישראל', 'Bleu Israël', 'Azul Israel', 'Ізраїльський синій'],
        silver:  ['#a7acb4', 'Silber', 'Silver', 'כסף', 'Argent', 'Plata', 'Срібло'],
        sage:    ['#86a081', 'Salbeigrün', 'Sage green', 'ירוק מרווה', 'Vert sauge', 'Verde salvia', 'Шавлієвий'],
        teal:    ['#238384', 'Petrol', 'Teal', 'טורקיז כהה', 'Bleu pétrole', 'Verde petróleo', 'Бірюзовий'],
        violet:  ['#8c6fce', 'Violett', 'Violet', 'סגול', 'Violet', 'Violeta', 'Фіолетовий'],
        rose:    ['#cd7897', 'Rosé', 'Rose', 'ורוד', 'Rosé', 'Rosa', 'Рожевий'],
        copper:  ['#ba7856', 'Kupfer', 'Copper', 'נחושת', 'Cuivre', 'Cobre', 'Мідь']
    };
    const labels = {
        accent: ['Akzentfarbe', 'Accent color', 'צבע הדגשה', 'Couleur d’accent', 'Color de acento', 'Акцентний колір'],
        system: ['Android-Systemfarbe', 'Android system color', 'צבע מערכת Android', 'Couleur système Android', 'Color del sistema Android', 'Системний колір Android'],
        custom: ['Eigene Farbe', 'Custom color', 'צבע מותאם אישית', 'Couleur personnalisée', 'Color personalizado', 'Власний колір'],
        preview: ['Akzentvorschau', 'Accent preview', 'תצוגה מקדימה של ההדגשה', 'Aperçu de l’accent', 'Vista previa del acento', 'Попередній перегляд акценту'],
        try: ['Ausprobieren', 'Try it', 'נסו', 'Essayer', 'Probar', 'Спробувати'],
        fallback: ['Android-Systemfarbe nicht verfügbar. Chanukkia Live Standard ist aktiv.', 'Android system color unavailable. Chanukkia Live Default is active.', 'צבע מערכת Android אינו זמין. ברירת המחדל של Chanukkia Live פעילה.', 'Couleur système Android indisponible. Chanukkia Live par défaut est actif.', 'Color del sistema Android no disponible. Se usa el color predeterminado de Chanukkia Live.', 'Системний колір Android недоступний. Активний стандарт Chanukkia Live.'],
        default: ['Chanukkia Live Standard', 'Chanukkia Live Default', 'ברירת המחדל של Chanukkia Live', 'Chanukkia Live par défaut', 'Predeterminado de Chanukkia Live', 'Стандарт Chanukkia Live']
    };
    const modes = ['default', 'system', ...Object.keys(presets), 'custom'];
    const roles = ['--primary', '--on-primary', '--primary-container', '--on-primary-container'];
    const surfaceRoles = ['--surface', '--surface-container', '--surface-container-high', '--surface-field'];
    let android;
    let controls;
    let language;

    function hexChannels(hex) {
        return [1, 3, 5].map(start => parseInt(hex.slice(start, start + 2), 16));
    }

    function mix(a, b, weight) {
        const second = hexChannels(b);
        return '#' + hexChannels(a).map((channel, i) =>
            Math.round(channel + (second[i] - channel) * weight).toString(16).padStart(2, '0')
        ).join('');
    }

    function luminance(hex) {
        const weights = [.2126, .7152, .0722];
        return hexChannels(hex).reduce((sum, channel, i) => {
            const srgb = channel / 255;
            const linear = srgb <= .04045 ? srgb / 12.92 : ((srgb + .055) / 1.055) ** 2.4;
            return sum + weights[i] * linear;
        }, 0);
    }

    function contrast(a, b) {
        const values = [luminance(a), luminance(b)];
        return (Math.max(...values) + .05) / (Math.min(...values) + .05);
    }

    function withContrast(color, toward, backgrounds) {
        for (let step = 0; step < 100; step++) {
            const candidate = mix(color, toward, step / 100);
            if (backgrounds.every(background => contrast(candidate, background) >= 4.5)) {
                return candidate;
            }
        }
        return toward;
    }

    function paletteFor(candidate, dark, surfaces) {
        const foregroundAnchor = dark ? '#ffffff' : '#000000';
        const backgroundAnchor = dark ? '#000000' : '#ffffff';
        const [primary, onPrimary, container, onContainer] = candidate;
        const accessiblePrimary = withContrast(primary, foregroundAnchor, surfaces);
        return [
            accessiblePrimary,
            withContrast(onPrimary, backgroundAnchor, [accessiblePrimary]),
            container,
            withContrast(onContainer, foregroundAnchor, [container])
        ];
    }

    function fromSeed(seed, dark) {
        return dark
            ? [mix(seed, '#ffffff', .24), mix(seed, '#000000', .86),
               mix(seed, '#000000', .66), mix(seed, '#ffffff', .82)]
            : [mix(seed, '#000000', .24), mix(seed, '#ffffff', .98),
               mix(seed, '#ffffff', .78), mix(seed, '#000000', .72)];
    }

    function apply() {
        const darkSystem = android?.dark ?? darkQuery.matches;
        const mode = prefs.theme === 'system' ? (darkSystem ? 'dark' : 'light') : prefs.theme;
        const dark = mode !== 'light';
        root.dataset.palette = mode;
        document.body.dataset.theme = prefs.theme;

        const style = getComputedStyle(root);
        const systemPalette = dark ? android?.darkPalette : android?.lightPalette;
        const seed = prefs.accent === 'custom' ? prefs.accentColor : presets[prefs.accent]?.[0];
        const candidate = prefs.accent === 'system' ? systemPalette : seed && fromSeed(seed, dark);
        const palette = candidate && paletteFor(candidate, dark,
            surfaceRoles.map(role => style.getPropertyValue(role).trim()));
        roles.forEach((role, i) => {
            if (palette) root.style.setProperty(role, palette[i]);
            else root.style.removeProperty(role);
        });

        document.querySelector('meta[name="theme-color"]').content = style.getPropertyValue('--surface').trim();
        if (controls) {
            controls.theme.value = prefs.theme;
            controls.accent.value = prefs.accent;
            controls.picker.value = prefs.accentColor;
            controls.custom.hidden = prefs.accent !== 'custom';
            controls.fallback.hidden = prefs.accent !== 'system' || !!systemPalette;
        }
    }

    function localize() {
        if (!controls || language === prefs.language) return;
        language = prefs.language;
        const text = key => localization.choose(language,...labels[key]);
        controls.theme.querySelector('[value="oled"]').textContent = 'OLED';
        controls.accentLabel.textContent = text('accent');
        controls.colorLabel.textContent = text('custom');
        controls.previewLabel.textContent = text('preview');
        controls.sample.textContent = text('try');
        controls.fallback.textContent = text('fallback');
        controls.accent.replaceChildren(...modes.map(mode => new Option(
            presets[mode] ? localization.choose(language,...presets[mode].slice(1)) : text(mode), mode
        )));
        controls.accent.value = prefs.accent;
    }

    function init(panel) {
        panel.querySelector('#theme').closest('.setting').insertAdjacentHTML('afterend', '<div class="accent-settings">' +
            '<div class="setting"><label for="accent" id="accentLabel"></label><select id="accent"></select></div>' +
            '<div class="setting" id="accentCustom" hidden><label for="accentColor" id="accentColorLabel"></label>' +
            '<input type="color" id="accentColor"></div>' +
            '<p class="fine" id="accentFallback" role="status" hidden></p>' +
            '<div class="accent-preview" role="group" aria-labelledby="accentPreviewLabel">' +
            '<span id="accentPreviewLabel"></span>' +
            '<button type="button" class="primary" id="accentSample" aria-pressed="false"></button></div></div>');
        const get = id => document.getElementById(id);
        controls = {
            theme: get('theme'), accent: get('accent'), accentLabel: get('accentLabel'),
            picker: get('accentColor'), colorLabel: get('accentColorLabel'), custom: get('accentCustom'),
            fallback: get('accentFallback'), previewLabel: get('accentPreviewLabel'), sample: get('accentSample')
        };
        function update(key, value) {
            prefs[key] = value;
            apply();
            persist();
        }
        controls.theme.onchange = event => update('theme', event.target.value);
        controls.accent.onchange = event => update('accent', event.target.value);
        controls.picker.oninput = controls.picker.onchange = event => {
            if (prefs.accentColor !== event.target.value) update('accentColor', event.target.value);
        };
        controls.sample.onclick = () => controls.sample.setAttribute('aria-pressed',
            String(controls.sample.getAttribute('aria-pressed') !== 'true'));
        const onSystemThemeChanged = () => { if (!android) apply(); };
        if (darkQuery.addEventListener) darkQuery.addEventListener('change', onSystemThemeChanged);
        else darkQuery.addListener(onSystemThemeChanged);
        localize();
        apply();
    }

    return {
        init, apply, localize,
        valid: values => themes.includes(values.theme) && modes.includes(values.accent) && hasColor(values.accentColor),
        normalize(values) {
            if (!themes.includes(values.theme)) values.theme = 'system';
            if (!modes.includes(values.accent)) values.accent = 'default';
            if (!hasColor(values.accentColor)) values.accentColor = presets.brass[0];
        },
        setAndroid(dark, lightPalette, darkPalette) {
            const validate = palette => Array.isArray(palette) && palette.length === roles.length &&
                palette.every(hasColor) ? palette : null;
            android = {dark: dark === true, lightPalette: validate(lightPalette), darkPalette: validate(darkPalette)};
            apply();
        }
    };
})();

window.updateAndroidAppearance = appearance.setAndroid;
