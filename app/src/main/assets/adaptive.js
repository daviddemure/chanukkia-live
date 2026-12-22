/* Adapt the layout without changing the WebView's system text zoom. */
const adaptive = (() => {
    const root = document.documentElement;
    const compactQuery = matchMedia('(orientation: landscape) and (max-height: 599px)');
    const changes = new EventTarget();
    let nativeCompact;
    let compact = compactQuery.matches;
    const selectValues = new Map();

    function updateOrientation() {
        const next = nativeCompact ?? compactQuery.matches;
        root.toggleAttribute('data-compact-landscape', next);
        if (next !== compact) {
            compact = next;
            const event = new Event('change');
            event.matches = next;
            changes.dispatchEvent(event);
        }
    }

    function showSelectedValues() {
        for (const [select, value] of selectValues) {
            const selected = select.selectedOptions[0];
            const text = selected?.textContent ?? '';
            if (value.textContent !== text) value.textContent = text;
            value.lang = selected?.lang || select.lang;
            // Programmatic option rebuilding can resize the visible label.
            value.dir = 'auto';
        }
    }

    function enhanceSelects() {
        for (const select of document.querySelectorAll('select')) {
            if (selectValues.has(select) || select.multiple || select.size > 1) continue;
            const field = document.createElement('span');
            field.className = 'select-field';
            const value = document.createElement('span');
            value.className = 'select-value';
            value.setAttribute('aria-hidden', 'true');
            select.before(field);
            field.append(value, select);
            selectValues.set(select, value);
        }
        showSelectedValues();
    }

    function init() {
        enhanceSelects();
        document.addEventListener('change', event => {
            if (selectValues.has(event.target)) showSelectedValues();
        });
        const header = document.querySelector('header');
        const navigation = document.querySelector('nav');
        if (typeof ResizeObserver === 'function') {
            const observe = new ResizeObserver(() => {
                root.style.setProperty('--header-inset', header.offsetHeight + 'px');
                root.style.setProperty('--navigation-inset', navigation.offsetHeight + 'px');
            });
            observe.observe(header);
            observe.observe(navigation);
        }
    }

    updateOrientation();
    if (compactQuery.addEventListener) compactQuery.addEventListener('change', updateOrientation);
    else compactQuery.addListener(updateOrientation);
    addEventListener('resize', updateOrientation);

    return {
        init, showSelectedValues,
        get matches() { return compact; },
        addEventListener: changes.addEventListener.bind(changes),
        setAndroid(isCompactLandscape, fontScale) {
            nativeCompact = isCompactLandscape;
            root.toggleAttribute('data-large-text', fontScale >= 1.5);
            updateOrientation();
        }
    };
})();
window.updateAndroidLayout = adaptive.setAndroid;
