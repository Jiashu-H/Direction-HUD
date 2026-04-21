package com.hjsmc.directionhud.hud;

public final class HudFadeProfile {
    private final int left;
    private final int right;
    private final int leftFadeEnd;
    private final int rightFadeStart;
    private final float edgeAlpha;

    public HudFadeProfile(int left, int length, int edgeOpacityPercent) {
        int fadeWidth = Math.max(1, Math.round(length * 0.25f));
        this.left = left;
        this.right = left + length;
        this.leftFadeEnd = left + fadeWidth;
        this.rightFadeStart = this.right - fadeWidth;
        this.edgeAlpha = clamp(edgeOpacityPercent / 100.0f);
    }

    public float alphaAt(float x) {
        if (x <= left) {
            return edgeAlpha;
        }
        if (x >= right) {
            return edgeAlpha;
        }
        if (x < leftFadeEnd) {
            float t = (x - left) / (leftFadeEnd - left);
            return lerp(edgeAlpha, 1.0f, t);
        }
        if (x > rightFadeStart) {
            float t = (right - x) / (right - rightFadeStart);
            return lerp(edgeAlpha, 1.0f, t);
        }
        return 1.0f;
    }

    public int colorAt(int color, float x) {
        return applyAlpha(color, alphaAt(x));
    }

    public int left() {
        return left;
    }

    public int right() {
        return right;
    }

    public int leftFadeEnd() {
        return leftFadeEnd;
    }

    public int rightFadeStart() {
        return rightFadeStart;
    }

    public float edgeAlpha() {
        return edgeAlpha;
    }

    public static int applyAlpha(int color, float alphaMultiplier) {
        int alpha = (color >>> 24) & 0xFF;
        int adjustedAlpha = Math.round(alpha * clamp(alphaMultiplier));
        return (adjustedAlpha << 24) | (color & 0x00FFFFFF);
    }

    private static float lerp(float start, float end, float t) {
        return start + (end - start) * clamp(t);
    }

    private static float clamp(float value) {
        return Math.max(0.0f, Math.min(1.0f, value));
    }
}
