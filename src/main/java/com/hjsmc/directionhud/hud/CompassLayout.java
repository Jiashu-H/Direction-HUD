package com.hjsmc.directionhud.hud;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class CompassLayout {
    private static final int DEFAULT_LINE_LENGTH = 112;
    private static final int BASE_VISIBLE_WIDTH = 100;
    private static final int HORIZONTAL_PADDING = 12;
    public static final int NORTH_COLOR = 0xFFE60909;

    private CompassLayout() {
    }

    public static int rotationFromYaw(float yaw) {
        int rotation = Math.round(((yaw % 360.0f) / 360.0f) * 200.0f);
        return rotation < 0 ? 200 + rotation : rotation;
    }

    public static List<Marker> markersForRotation(int rotation, boolean inverted, boolean colorNorth) {
        return markersForRotation(rotation, inverted, colorNorth, DEFAULT_LINE_LENGTH);
    }

    public static List<Marker> markersForRotation(int rotation, boolean inverted, boolean colorNorth, int lineLength) {
        int swapSides = inverted ? -1 : 1;
        float scale = Math.max(8, lineLength - HORIZONTAL_PADDING) / (float) BASE_VISIBLE_WIDTH;
        List<Marker> markers = new ArrayList<>();

        if (rotation > 0 && rotation <= 100) {
            markers.add(new Marker("W", offsetX(50, rotation, swapSides, scale), 0, -1));
        }

        if (rotation > 25 && rotation <= 125) {
            markers.add(new Marker("NW", offsetX(75, rotation, swapSides, scale), 0, -1));
        }

        if (rotation > 50 && rotation <= 150) {
            markers.add(new Marker("N", offsetX(100, rotation, swapSides, scale), 0, colorNorth ? NORTH_COLOR : -1));
        }

        if (rotation > 75 && rotation <= 175) {
            markers.add(new Marker("NE", offsetX(125, rotation, swapSides, scale), 0, -1));
        }

        if (rotation > 100 && rotation <= 200) {
            markers.add(new Marker("E", offsetX(150, rotation, swapSides, scale), 0, -1));
        }

        if (rotation >= 125) {
            markers.add(new Marker("SE", offsetX(175, rotation, swapSides, scale), 0, -1));
        } else if (rotation <= 25) {
            markers.add(new Marker("SE", offsetX(-25, rotation, swapSides, scale), 0, -1));
        }

        if (rotation >= 150) {
            markers.add(new Marker("S", offsetX(200, rotation, swapSides, scale), 0, -1));
        } else if (rotation <= 50) {
            markers.add(new Marker("S", offsetX(0, rotation, swapSides, scale), 0, -1));
        }

        if (rotation >= 175) {
            markers.add(new Marker("SW", offsetX(225, rotation, swapSides, scale), 0, -1));
        } else if (rotation <= 75) {
            markers.add(new Marker("SW", offsetX(25, rotation, swapSides, scale), 0, -1));
        }

        markers.sort(Comparator.comparingInt(marker -> marker.xOffset() * swapSides));
        return List.copyOf(markers);
    }

    private static int offsetX(int anchor, int rotation, int swapSides, float scale) {
        return Math.round((anchor - rotation) * swapSides * scale);
    }

    public record Marker(String text, int xOffset, int yOffset, int color) {
    }
}
