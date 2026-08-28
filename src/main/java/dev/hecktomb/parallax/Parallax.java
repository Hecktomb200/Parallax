package dev.hecktomb.parallax;

import com.mojang.logging.LogUtils;
import dev.hecktomb.parallax.registry.ParallaxBlocks;
import dev.hecktomb.parallax.registry.ParallaxCreativeTabs;
import dev.hecktomb.parallax.registry.ParallaxItems;
import dev.hecktomb.parallax.registry.ParallaxDataComponents;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

/**
 * Main entry point for Parallax.
 *
 * This class should initialize the mod's major registries and shared systems.
 * Individual content definitions belong in their own registry or feature
 * classes rather than directly in this class.
 */
@Mod(Parallax.MOD_ID)
public final class Parallax {

    public static final String MOD_ID = "parallax";

    public static final Logger LOGGER = LogUtils.getLogger();

    public Parallax(IEventBus modEventBus, ModContainer modContainer) {
        ParallaxDataComponents.register(modEventBus);
        ParallaxBlocks.register(modEventBus);
        ParallaxItems.register(modEventBus);
        ParallaxCreativeTabs.register(modEventBus);

        LOGGER.info("Initializing Parallax");
    }
}