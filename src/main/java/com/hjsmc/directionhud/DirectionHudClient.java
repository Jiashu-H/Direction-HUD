package com.hjsmc.directionhud;

import com.hjsmc.directionhud.hud.DirectionHudOverlay;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = DirectionHud.MODID, dist = Dist.CLIENT)
public final class DirectionHudClient {
    public DirectionHudClient(IEventBus modEventBus, ModContainer container) {
        modEventBus.addListener(DirectionHudOverlay::registerGuiLayers);
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }
}
