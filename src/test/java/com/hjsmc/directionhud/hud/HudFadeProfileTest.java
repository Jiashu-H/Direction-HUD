package com.hjsmc.directionhud.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HudFadeProfileTest {
    @Test
    void alphaTransitionsLinearlyAcrossLeftCenterAndRightSections() {
        HudFadeProfile profile = new HudFadeProfile(100, 200, 25);

        assertEquals(0.25f, profile.alphaAt(100), 0.0001f);
        assertEquals(0.625f, profile.alphaAt(125), 0.0001f);
        assertEquals(1.0f, profile.alphaAt(150), 0.0001f);
        assertEquals(1.0f, profile.alphaAt(200), 0.0001f);
        assertEquals(1.0f, profile.alphaAt(250), 0.0001f);
        assertEquals(0.625f, profile.alphaAt(275), 0.0001f);
        assertEquals(0.25f, profile.alphaAt(300), 0.0001f);
    }

    @Test
    void applyAlphaPreservesRgbChannels() {
        assertEquals(0x40E60909, HudFadeProfile.applyAlpha(0xFFE60909, 0.25f));
        assertEquals(0x1AFFFFFF, HudFadeProfile.applyAlpha(0x66FFFFFF, 0.25f));
        assertEquals(0x00000000, HudFadeProfile.applyAlpha(0xFF000000, 0.0f));
    }

    @Test
    void colorAtUsesHorizontalFadeProfile() {
        HudFadeProfile profile = new HudFadeProfile(100, 200, 25);

        assertEquals(0x40FFFFFF, profile.colorAt(0xFFFFFFFF, 100));
        assertEquals(0xFFFFFFFF, profile.colorAt(0xFFFFFFFF, 200));
        assertEquals(0x40E60909, profile.colorAt(0xFFE60909, 300));
    }
}
