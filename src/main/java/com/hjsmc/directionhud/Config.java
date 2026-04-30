package com.hjsmc.directionhud;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue ENABLED;
    public static final ModConfigSpec.BooleanValue IMMERSIVE_COMPASS;
    public static final ModConfigSpec.BooleanValue COLOR_NORTH;
    public static final ModConfigSpec.BooleanValue INVERT_COMPASS;
    public static final ModConfigSpec.BooleanValue DIRECTION_NUMBER_ENABLED;
    public static final ModConfigSpec.IntValue X_OFFSET;
    public static final ModConfigSpec.IntValue Y_OFFSET;
    public static final ModConfigSpec.IntValue BAR_HEIGHT;
    public static final ModConfigSpec.IntValue LINE_THICKNESS;
    public static final ModConfigSpec.IntValue LINE_LENGTH;
    public static final ModConfigSpec.BooleanValue EDGE_FADE_ENABLED;
    public static final ModConfigSpec.IntValue EDGE_FADE_OPACITY;
    public static final ModConfigSpec.BooleanValue COORDINATES_ENABLED;
    public static final ModConfigSpec.IntValue COORDINATE_FONT_SIZE;
    public static final ModConfigSpec.ConfigValue<Integer> COORDINATE_OFFSET_Y;
    public static final ModConfigSpec.IntValue COORDINATE_SPACING;
    public static final ModConfigSpec.IntValue COORDINATE_DECIMALS;
    static final ModConfigSpec SPEC;

    static {
        BUILDER.comment("Compass HUD settings").push("hud");

        ENABLED = BUILDER
                .comment("Enable the compass HUD.")
                .translation("directionhud.configuration.hud.enabled")
                .define("enabled", true);

        IMMERSIVE_COMPASS = BUILDER
                .comment("Only render the compass HUD when the player carries a compass.")
                .translation("directionhud.configuration.hud.immersiveCompass")
                .define("immersiveCompass", false);

        COLOR_NORTH = BUILDER
                .comment("Render the north marker in red.")
                .translation("directionhud.configuration.hud.colorNorth")
                .define("colorNorth", true);

        INVERT_COMPASS = BUILDER
                .comment("Swap the compass scrolling direction.")
                .translation("directionhud.configuration.hud.invertCompass")
                .define("invertCompass", false);

        DIRECTION_NUMBER_ENABLED = BUILDER
                .comment("Render the current compass heading number at the center of the HUD bar.")
                .translation("directionhud.configuration.hud.directionNumber")
                .define("directionNumber", true);

        X_OFFSET = BUILDER
                .comment("Horizontal offset from the screen center in pixels.")
                .translation("directionhud.configuration.hud.xOffset")
                .defineInRange("xOffset", 0, -1000, 1000);

        Y_OFFSET = BUILDER
                .comment("Vertical offset from the top of the screen in pixels.")
                .translation("directionhud.configuration.hud.yOffset")
                .defineInRange("yOffset", 5, 0, 1000);

        BAR_HEIGHT = BUILDER
                .comment("Height of the translucent center bar in pixels.")
                .translation("directionhud.configuration.hud.barHeight")
                .defineInRange("barHeight", 16, 1, 100);

        LINE_THICKNESS = BUILDER
                .comment("Thickness of the top and bottom boundary lines in pixels.")
                .translation("directionhud.configuration.hud.lineThickness")
                .defineInRange("lineThickness", 1, 1, 20);

        LINE_LENGTH = BUILDER
                .comment("Horizontal length of the compass HUD in pixels.")
                .translation("directionhud.configuration.hud.lineLength")
                .defineInRange("lineLength", 256, 32, 1000);

        EDGE_FADE_ENABLED = BUILDER
                .comment("Enable horizontal edge fading for the compass HUD.")
                .translation("directionhud.configuration.hud.edgeFadeEnabled")
                .define("edgeFadeEnabled", true);

        EDGE_FADE_OPACITY = BUILDER
                .comment("Opacity percentage retained at the left and right edges of the compass HUD.")
                .translation("directionhud.configuration.hud.edgeFadeOpacity")
                .defineInRange("edgeFadeOpacity", 25, 0, 100);

        BUILDER.pop();
        BUILDER.comment("Coordinate display settings").push("coordinates");

        COORDINATES_ENABLED = BUILDER
                .comment("Render the player's XYZ coordinates below the compass.")
                .translation("directionhud.configuration.coordinates.enabled")
                .define("enabled", true);

        COORDINATE_FONT_SIZE = BUILDER
                .comment("Font size for the coordinate display.")
                .translation("directionhud.configuration.coordinates.fontSize")
                .defineInRange("fontSize", 12, 4, 32);

        COORDINATE_OFFSET_Y = BUILDER
                .comment("Vertical distance from the HUD bar to the coordinates in pixels.")
                .translation("directionhud.configuration.coordinates.offsetY")
                .define("offsetY", 2, value -> value instanceof Integer distance && distance >= -20 && distance <= 100);

        COORDINATE_SPACING = BUILDER
                .comment("Horizontal center spacing between the X, Y, and Z values in pixels.")
                .translation("directionhud.configuration.coordinates.spacing")
                .defineInRange("spacing", 42, 0, 500);

        COORDINATE_DECIMALS = BUILDER
                .comment("Number of decimal places shown for coordinates.")
                .translation("directionhud.configuration.coordinates.decimals")
                .defineInRange("decimals", 0, 0, 3);

        BUILDER.pop();
        SPEC = BUILDER.build();
    }

    private Config() {
    }
}
