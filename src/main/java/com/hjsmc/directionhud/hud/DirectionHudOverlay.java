package com.hjsmc.directionhud.hud;

import com.hjsmc.directionhud.Config;
import com.hjsmc.directionhud.DirectionHud;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;

public final class DirectionHudOverlay {
    private static final int BACKGROUND_COLOR = 0x66000000;
    private static final int OUTLINE_COLOR = 0xFF000000;
    private static final int CHROME_COLOR = 0xFFFFFFFF;
    private static final Identifier COMPASS_LAYER = Identifier.fromNamespaceAndPath(DirectionHud.MODID, "compass");

    private DirectionHudOverlay() {
    }

    public static void registerGuiLayers(RegisterGuiLayersEvent event) {
        event.registerAbove(VanillaGuiLayers.AFTER_CAMERA_DECORATIONS, COMPASS_LAYER, DirectionHudOverlay::render);
    }

    private static void render(GuiGraphicsExtractor guiGraphics, DeltaTracker deltaTracker) {
        Minecraft minecraft = Minecraft.getInstance();
        if (!shouldRender(minecraft)) {
            return;
        }

        int centerX = guiGraphics.guiWidth() / 2 + Config.X_OFFSET.getAsInt();
        int posY = Config.Y_OFFSET.getAsInt();
        int barHeight = Config.BAR_HEIGHT.getAsInt();
        int lineThickness = Config.LINE_THICKNESS.getAsInt();
        int lineLength = Config.LINE_LENGTH.getAsInt();
        float yaw = minecraft.gameRenderer.getMainCamera().yRot();
        int rotation = CompassLayout.rotationFromYaw(yaw);
        CompassChromeLayout.Chrome chrome = CompassChromeLayout.chrome(centerX, posY, lineLength, barHeight, lineThickness);
        HudFadeProfile fadeProfile = new HudFadeProfile(
                chrome.background().x(),
                chrome.background().width(),
                Config.EDGE_FADE_ENABLED.get() ? Config.EDGE_FADE_OPACITY.getAsInt() : 100);
        int textBaseY = CompassChromeLayout.textY(chrome.background().y(), barHeight, minecraft.font.lineHeight);

        drawFadedRect(guiGraphics, chrome.background(), BACKGROUND_COLOR, fadeProfile);
        drawOutline(guiGraphics, chrome.topOutline(), OUTLINE_COLOR, fadeProfile);
        drawOutline(guiGraphics, chrome.bottomOutline(), OUTLINE_COLOR, fadeProfile);
        drawFadedRect(guiGraphics, chrome.topLine(), CHROME_COLOR, fadeProfile);
        drawFadedRect(guiGraphics, chrome.bottomLine(), CHROME_COLOR, fadeProfile);

        boolean renderHeading = Config.DIRECTION_NUMBER_ENABLED.get();
        String headingText = renderHeading ? String.valueOf(headingFromYaw(yaw)) : "";
        int headingWidth = renderHeading ? minecraft.font.width(headingText) : 0;
        boolean headingOverlapsMarker = false;

        for (CompassLayout.Marker marker : CompassLayout.markersForRotation(rotation, Config.INVERT_COMPASS.get(), Config.COLOR_NORTH.get(), lineLength)) {
            int markerX = centerX + marker.xOffset();
            if (renderHeading && boundsOverlap(centerX, headingWidth, markerX, minecraft.font.width(marker.text()))) {
                headingOverlapsMarker = true;
            }
            int outlineColor = fadeProfile.colorAt(OUTLINE_COLOR, markerX);
            int fillColor = fadeProfile.colorAt(CHROME_COLOR, markerX);
            drawPointers(guiGraphics, CompassChromeLayout.pointerPair(markerX, chrome.background().y(), barHeight), outlineColor, fillColor);
            guiGraphics.centeredText(
                    minecraft.font,
                    marker.text(),
                    markerX,
                    textBaseY + marker.yOffset(),
                    fadeProfile.colorAt(marker.color(), markerX));
        }

        if (renderHeading && !headingOverlapsMarker) {
            guiGraphics.centeredText(
                    minecraft.font,
                    headingText,
                    centerX,
                    textBaseY,
                    fadeProfile.colorAt(CHROME_COLOR, centerX));
        }

        if (Config.COORDINATES_ENABLED.get()) {
            renderCoordinates(
                    guiGraphics,
                    minecraft,
                    centerX,
                    chrome.bottomLine().y() + chrome.bottomLine().height() + Config.COORDINATE_OFFSET_Y.get(),
                    Config.COORDINATE_SPACING.getAsInt(),
                    Config.COORDINATE_FONT_SIZE.getAsInt(),
                    Config.COORDINATE_DECIMALS.getAsInt());
        }
    }

    private static boolean shouldRender(Minecraft minecraft) {
        if (minecraft.player == null || minecraft.level == null) {
            return false;
        }

        if (minecraft.options.hideGui || minecraft.getDebugOverlay().showDebugScreen()) {
            return false;
        }

        if (!Config.ENABLED.get()) {
            return false;
        }

        return !Config.IMMERSIVE_COMPASS.get() || minecraft.player.getInventory().contains(new ItemStack(Items.COMPASS));
    }

    private static int headingFromYaw(float yaw) {
        return Math.floorMod(Math.round(yaw + 180.0f), 360);
    }

    private static boolean boundsOverlap(int firstCenterX, int firstWidth, int secondCenterX, int secondWidth) {
        int firstLeft = firstCenterX - firstWidth / 2;
        int firstRight = firstCenterX + firstWidth - firstWidth / 2;
        int secondLeft = secondCenterX - secondWidth / 2;
        int secondRight = secondCenterX + secondWidth - secondWidth / 2;
        return firstLeft < secondRight && secondLeft < firstRight;
    }

    private static void renderCoordinates(
            GuiGraphicsExtractor guiGraphics,
            Minecraft minecraft,
            int centerX,
            int posY,
            int spacing,
            int fontSize,
            int decimals) {
        String x = CoordinateDisplay.format(minecraft.player.getX(), decimals);
        String y = CoordinateDisplay.format(minecraft.player.getY(), decimals);
        String z = CoordinateDisplay.format(minecraft.player.getZ(), decimals);
        float scale = CoordinateDisplay.scaleForFontSize(fontSize);

        guiGraphics.pose().pushMatrix();
        guiGraphics.pose().scale(scale, scale);
        guiGraphics.centeredText(minecraft.font, x, Math.round(CoordinateDisplay.leftCenter(centerX, spacing) / scale), Math.round(posY / scale), -1);
        guiGraphics.centeredText(minecraft.font, y, Math.round(CoordinateDisplay.middleCenter(centerX) / scale), Math.round(posY / scale), -1);
        guiGraphics.centeredText(minecraft.font, z, Math.round(CoordinateDisplay.rightCenter(centerX, spacing) / scale), Math.round(posY / scale), -1);
        guiGraphics.pose().popMatrix();
    }

    private static void drawPointers(
            GuiGraphicsExtractor guiGraphics,
            CompassChromeLayout.PointerPair pointerPair,
            int outlineColor,
            int fillColor) {
        drawTriangle(guiGraphics, pointerPair.top().outline(), outlineColor);
        drawTriangle(guiGraphics, pointerPair.bottom().outline(), outlineColor);
        drawTriangle(guiGraphics, pointerPair.top().fill(), fillColor);
        drawTriangle(guiGraphics, pointerPair.bottom().fill(), fillColor);
    }

    private static void drawTriangle(GuiGraphicsExtractor guiGraphics, CompassChromeLayout.TriangleRows triangle, int color) {
        fill(guiGraphics, triangle.topRow(), color);
        fill(guiGraphics, triangle.middleRow(), color);
        fill(guiGraphics, triangle.bottomRow(), color);
    }

    private static void drawOutline(
            GuiGraphicsExtractor guiGraphics,
            CompassChromeLayout.HorizontalOutline outline,
            int color,
            HudFadeProfile fadeProfile) {
        drawFadedRect(guiGraphics, outline.top(), color, fadeProfile);
        drawFadedRect(guiGraphics, outline.bottom(), color, fadeProfile);
    }

    private static void drawFadedRect(
            GuiGraphicsExtractor guiGraphics,
            CompassChromeLayout.Rect rect,
            int color,
            HudFadeProfile fadeProfile) {
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }

        int rectLeft = rect.x();
        int rectRight = rect.x() + rect.width();
        int fadeLeftEnd = clamp(fadeProfile.leftFadeEnd(), rectLeft, rectRight);
        int fadeRightStart = clamp(fadeProfile.rightFadeStart(), rectLeft, rectRight);

        drawHorizontalGradient(
                guiGraphics,
                rectLeft,
                rect.y(),
                fadeLeftEnd,
                rect.y() + rect.height(),
                fadeProfile.colorAt(color, rectLeft),
                color);
        fill(guiGraphics, new CompassChromeLayout.Rect(fadeLeftEnd, rect.y(), fadeRightStart - fadeLeftEnd, rect.height()), color);
        drawHorizontalGradient(
                guiGraphics,
                fadeRightStart,
                rect.y(),
                rectRight,
                rect.y() + rect.height(),
                color,
                fadeProfile.colorAt(color, rectRight));
    }

    private static void drawHorizontalGradient(
            GuiGraphicsExtractor guiGraphics,
            int left,
            int top,
            int right,
            int bottom,
            int leftColor,
            int rightColor) {
        if (right <= left || bottom <= top) {
            return;
        }

        guiGraphics.pose().pushMatrix();
        guiGraphics.pose().translate(right, top);
        guiGraphics.pose().rotate((float) (Math.PI / 2.0));
        guiGraphics.fillGradient(0, 0, bottom - top, right - left, rightColor, leftColor);
        guiGraphics.pose().popMatrix();
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    private static void fill(GuiGraphicsExtractor guiGraphics, CompassChromeLayout.Rect rect, int color) {
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        guiGraphics.fill(rect.x(), rect.y(), rect.x() + rect.width(), rect.y() + rect.height(), color);
    }
}
