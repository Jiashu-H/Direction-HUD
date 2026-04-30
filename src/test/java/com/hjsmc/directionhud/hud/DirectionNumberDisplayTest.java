package com.hjsmc.directionhud.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DirectionNumberDisplayTest {
    @Test
    void headingUsesCompassDegreesWithNorthAtZero() {
        assertEquals(180, DirectionNumberDisplay.headingFromYaw(0.0f));
        assertEquals(270, DirectionNumberDisplay.headingFromYaw(90.0f));
        assertEquals(90, DirectionNumberDisplay.headingFromYaw(-90.0f));
        assertEquals(0, DirectionNumberDisplay.headingFromYaw(180.0f));
    }

    @Test
    void headingWrapsAfterRounding() {
        assertEquals(0, DirectionNumberDisplay.headingFromYaw(179.6f));
        assertEquals(359, DirectionNumberDisplay.headingFromYaw(179.4f));
    }

    @Test
    void directionNumberIsVisibleWhenMarkerLabelsDoNotOverlapCenterText() {
        DirectionNumberDisplay.LabelBounds number = DirectionNumberDisplay.LabelBounds.fromCenter(100, 18);
        List<DirectionNumberDisplay.LabelBounds> markers = List.of(
                DirectionNumberDisplay.LabelBounds.fromCenter(60, 6),
                DirectionNumberDisplay.LabelBounds.fromCenter(140, 12));

        assertTrue(DirectionNumberDisplay.shouldRender(number, markers));
    }

    @Test
    void directionNumberIsHiddenWhenMarkerLabelOverlapsCenterText() {
        DirectionNumberDisplay.LabelBounds number = DirectionNumberDisplay.LabelBounds.fromCenter(100, 18);
        List<DirectionNumberDisplay.LabelBounds> markers = List.of(
                DirectionNumberDisplay.LabelBounds.fromCenter(91, 6));

        assertFalse(DirectionNumberDisplay.shouldRender(number, markers));
    }
}
