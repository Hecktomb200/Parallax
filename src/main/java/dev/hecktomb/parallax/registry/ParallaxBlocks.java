package dev.hecktomb.parallax.registry;

import dev.hecktomb.parallax.Parallax;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Registers all blocks belonging to Parallax.
 */
public final class ParallaxBlocks {

    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(Parallax.MOD_ID);

    /**
     * A dense block formed from compressed Astralite Crystal.
     *
     * This is currently a decorative and storage block. It will later serve as
     * a valid structural component for Astral Flux machinery and rituals.
     */
    public static final DeferredBlock<Block> ASTRALITE_BLOCK =
            BLOCKS.registerSimpleBlock(
                    "astralite_block",
                    BlockBehaviour.Properties.of()
                            .mapColor(MapColor.COLOR_PURPLE)
                            .strength(3.0F, 6.0F)
                            .sound(SoundType.AMETHYST)
                            .requiresCorrectToolForDrops()
            );

    private ParallaxBlocks() {
    }

    public static void register(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
    }
}