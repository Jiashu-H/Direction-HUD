package com.hjsmc.directionhud;

import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

@Mod(DirectionHud.MODID)
public final class DirectionHud {
    public static final String MODID = "directionhud";

    public DirectionHud(ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.CLIENT, Config.SPEC);
    }
}
