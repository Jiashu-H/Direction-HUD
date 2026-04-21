package com.hjsmc.directionhud.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CompassChromeLayoutTest {
    @Test
    void chromeUsesConfiguredDimensions() {
        CompassChromeLayout.Chrome chrome = CompassChromeLayout.chrome(100, 10, 120, 7, 2);

        assertEquals(new CompassChromeLayout.HorizontalOutline(
                new CompassChromeLayout.Rect(40, 9, 120, 1),
                new CompassChromeLayout.Rect(40, 12, 120, 1)), chrome.topOutline());
        assertEquals(new CompassChromeLayout.Rect(40, 10, 120, 2), chrome.topLine());
        assertEquals(new CompassChromeLayout.Rect(40, 12, 120, 7), chrome.background());
        assertEquals(new CompassChromeLayout.Rect(40, 19, 120, 2), chrome.bottomLine());
        assertEquals(new CompassChromeLayout.HorizontalOutline(
                new CompassChromeLayout.Rect(40, 18, 120, 1),
                new CompassChromeLayout.Rect(40, 21, 120, 1)), chrome.bottomOutline());
    }

    @Test
    void pointerPairCreatesTopAndBottomInwardOutlinedTriangles() {
        CompassChromeLayout.PointerPair pointerPair = CompassChromeLayout.pointerPair(100, 12, 12);

        assertEquals(new CompassChromeLayout.TriangleRows(
                new CompassChromeLayout.Rect(98, 12, 5, 1),
                new CompassChromeLayout.Rect(99, 13, 3, 1),
                new CompassChromeLayout.Rect(100, 14, 1, 1)), pointerPair.top().outline());
        assertEquals(new CompassChromeLayout.TriangleRows(
                new CompassChromeLayout.Rect(99, 12, 3, 1),
                new CompassChromeLayout.Rect(100, 13, 1, 1),
                CompassChromeLayout.Rect.EMPTY), pointerPair.top().fill());

        assertEquals(new CompassChromeLayout.TriangleRows(
                new CompassChromeLayout.Rect(100, 21, 1, 1),
                new CompassChromeLayout.Rect(99, 22, 3, 1),
                new CompassChromeLayout.Rect(98, 23, 5, 1)), pointerPair.bottom().outline());
        assertEquals(new CompassChromeLayout.TriangleRows(
                CompassChromeLayout.Rect.EMPTY,
                new CompassChromeLayout.Rect(100, 22, 1, 1),
                new CompassChromeLayout.Rect(99, 23, 3, 1)), pointerPair.bottom().fill());
    }

    @Test
    void textYCentersTextWithinBar() {
        assertEquals(12, CompassChromeLayout.textY(10, 12, 9));
        assertEquals(10, CompassChromeLayout.textY(10, 7, 9));
    }
}
