package com.hjsmc.directionhud.hud;

import java.util.List;

public final class DirectionNumberDisplay {
    private DirectionNumberDisplay() {
    }

    public static int headingFromYaw(float yaw) {
        return Math.floorMod(Math.round(yaw + 180.0f), 360);
    }

    public static boolean shouldRender(LabelBounds number, List<LabelBounds> markers) {
        for (LabelBounds marker : markers) {
            if (number.overlaps(marker)) {
                return false;
            }
        }
        return true;
    }

    public record LabelBounds(int left, int right) {
        public static LabelBounds fromCenter(int centerX, int width) {
            int halfLeft = width / 2;
            int halfRight = width - halfLeft;
            return new LabelBounds(centerX - halfLeft, centerX + halfRight);
        }

        public boolean overlaps(LabelBounds other) {
            return left < other.right && other.left < right;
        }
    }
}
