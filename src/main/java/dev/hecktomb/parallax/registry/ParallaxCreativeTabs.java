package dev.hecktomb.parallax.registry;

import dev.hecktomb.parallax.Parallax;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Registers Parallax's custom creative-mode tabs.
 */
public final class ParallaxCreativeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Parallax.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> PARALLAX_TAB =
            CREATIVE_TABS.register(
                    "parallax",
                    () -> CreativeModeTab.builder()
                            .title(Component.translatable("itemGroup.parallax"))
                            .icon(() -> ParallaxItems.ASTRALITE_CRYSTAL.get()
                                    .getDefaultInstance())
                            .displayItems((parameters, output) -> {
                                output.accept(ParallaxItems.ASTRALITE_CRYSTAL.get());
                                output.accept(ParallaxItems.ASTRALITE_BLOCK.get());
                                output.accept(ParallaxItems.ASTRALITE_BLADE.get());
                            })
                            .build()
            );

    private ParallaxCreativeTabs() {
        // Registry classes should not be instantiated.
    }

    /**
     * Attaches this registry to NeoForge's mod event bus.
     */
    public static void register(IEventBus modEventBus) {
        CREATIVE_TABS.register(modEventBus);
    }
}