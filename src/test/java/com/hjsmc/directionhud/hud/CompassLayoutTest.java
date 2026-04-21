package com.hjsmc.directionhud.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class CompassLayoutTest {
    @Test
    void markersNearNorthUseDiagonalLabelsInsteadOfDots() {
        List<String> texts = CompassLayout.markersForRotation(100, false, true)
                .stream()
                .map(CompassLayout.Marker::text)
                .toList();

        assertTrue(texts.contains("NW"));
        assertTrue(texts.contains("NE"));
        assertFalse(texts.contains("."));
    }

    @Test
    void markersNearSouthUseDiagonalLabelsInsteadOfDots() {
        List<String> texts = CompassLayout.markersForRotation(0, false, true)
                .stream()
                .map(CompassLayout.Marker::text)
                .toList();

        assertTrue(texts.contains("SE"));
        assertTrue(texts.contains("SW"));
        assertFalse(texts.contains("."));
    }

    @Test
    void diagonalLabelsShareTheSameBaselineAsCardinals() {
        Map<String, Integer> yOffsets = CompassLayout.markersForRotation(100, false, true)
                .stream()
                .collect(java.util.stream.Collectors.toMap(CompassLayout.Marker::text, CompassLayout.Marker::yOffset));

        assertTrue(yOffsets.containsKey("NW"));
        assertTrue(yOffsets.containsKey("N"));
        assertTrue(yOffsets.containsKey("NE"));
        assertTrue(yOffsets.get("NW") == 0);
        assertTrue(yOffsets.get("N") == 0);
        assertTrue(yOffsets.get("NE") == 0);
    }

    @Test
    void northMarkerUsesOpaqueRedColor() {
        Map<String, Integer> colors = CompassLayout.markersForRotation(100, false, true)
                .stream()
                .collect(java.util.stream.Collectors.toMap(CompassLayout.Marker::text, CompassLayout.Marker::color));

        assertEquals(0xFFE60909, colors.get("N"));
    }

    @Test
    void markersScaleWithConfiguredLineLength() {
        Map<String, Integer> xOffsets = CompassLayout.markersForRotation(100, false, true, 212)
                .stream()
                .collect(java.util.stream.Collectors.toMap(CompassLayout.Marker::text, CompassLayout.Marker::xOffset));

        assertEquals(-100, xOffsets.get("W"));
        assertEquals(-50, xOffsets.get("NW"));
        assertEquals(0, xOffsets.get("N"));
        assertEquals(50, xOffsets.get("NE"));
    }
}
