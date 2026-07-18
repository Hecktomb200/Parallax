package dev.hecktomb.parallax;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

/**
 * Client-only initialization for Parallax.
 *
 * Rendering, screens, client sound handling, and other client-specific systems
 * will eventually be initialized from this side of the mod.
 */
@Mod(value = Parallax.MOD_ID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = Parallax.MOD_ID, value = Dist.CLIENT)
public final class ParallaxClient {

    public ParallaxClient() {
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        Parallax.LOGGER.info("Initializing Parallax client");
    }
}