package com.hjsmc.directionhud.hud;

import java.util.Locale;

public final class CoordinateDisplay {
    private static final float BASE_FONT_SIZE = 9.0f;

    private CoordinateDisplay() {
    }

    public static String format(double value, int decimals) {
        return String.format(Locale.ROOT, "%." + decimals + "f", value);
    }

    public static float scaleForFontSize(int fontSize) {
        return fontSize / BASE_FONT_SIZE;
    }

    public static int leftCenter(int centerX, int spacing) {
        return centerX - spacing;
    }

    public static int middleCenter(int centerX) {
        return centerX;
    }

    public static int rightCenter(int centerX, int spacing) {
        return centerX + spacing;
    }
}
