package dev.hecktomb.parallax.registry;

import com.mojang.serialization.Codec;
import dev.hecktomb.parallax.Parallax;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

/**
 * Registers custom data stored on Parallax ItemStacks.
 */
public final class ParallaxDataComponents {

    public static final DeferredRegister.DataComponents DATA_COMPONENTS =
            DeferredRegister.createDataComponents(
                    Registries.DATA_COMPONENT_TYPE,
                    Parallax.MOD_ID
            );

    /**
     * Current Astral Charge stored by an item.
     */
    public static final Supplier<DataComponentType<Integer>> ASTRAL_CHARGE =
            DATA_COMPONENTS.registerComponentType(
                    "astral_charge",
                    builder -> builder
                            .persistent(Codec.INT)
            );

    private ParallaxDataComponents() {
    }

    public static void register(IEventBus modEventBus) {
        DATA_COMPONENTS.register(modEventBus);
    }
}