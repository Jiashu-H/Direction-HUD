package com.hjsmc.directionhud.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CoordinateDisplayTest {
    @Test
    void formatUsesConfiguredDecimalPlaces() {
        assertEquals("13", CoordinateDisplay.format(12.6, 0));
        assertEquals("12.35", CoordinateDisplay.format(12.345, 2));
        assertEquals("-7.125", CoordinateDisplay.format(-7.1254, 3));
    }

    @Test
    void scaleTracksConfiguredFontSize() {
        assertEquals(1.0f, CoordinateDisplay.scaleForFontSize(9));
        assertEquals(2.0f, CoordinateDisplay.scaleForFontSize(18));
        assertEquals(32.0f / 9.0f, CoordinateDisplay.scaleForFontSize(32));
    }

    @Test
    void centersUseConfiguredSpacing() {
        assertEquals(52, CoordinateDisplay.leftCenter(100, 48));
        assertEquals(100, CoordinateDisplay.middleCenter(100));
        assertEquals(148, CoordinateDisplay.rightCenter(100, 48));
    }
}
