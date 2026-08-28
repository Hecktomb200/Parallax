package dev.hecktomb.parallax.registry;

import dev.hecktomb.parallax.Parallax;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.SwordItem;

/**
 * Registers all items belonging to Parallax.
 *
 * Keeping item registration in one dedicated class prevents the main mod class
 * from becoming responsible for every piece of content in the project.
 */
public final class ParallaxItems {

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(Parallax.MOD_ID);

    /**
     * The first raw celestial resource in Parallax.
     *
     * It currently behaves as a normal item. Its special uses will come from
     * recipes, machines, and equipment added later.
     */
    public static final DeferredItem<Item> ASTRALITE_CRYSTAL =
            ITEMS.registerSimpleItem(
                    "astralite_crystal",
                    new Item.Properties()
            );
    /**
     * Inventory representation of the Astralite Block.
     */
    public static final DeferredItem<BlockItem> ASTRALITE_BLOCK =
            ITEMS.registerSimpleBlockItem(ParallaxBlocks.ASTRALITE_BLOCK);

    public static final DeferredItem<SwordItem> ASTRALITE_BLADE =
            ITEMS.register(
                    "astralite_blade",
                    () -> new SwordItem(
                            ParallaxToolTiers.ASTRALITE,
                            new Item.Properties().attributes(
                                    SwordItem.createAttributes(
                                            ParallaxToolTiers.ASTRALITE,
                                            3,
                                            -2.4F
                                    )
                            )
                    )
            );

    private ParallaxItems() {
        // Registry classes should not be instantiated.
    }

    /**
     * Attaches this registry to NeoForge's mod event bus.
     */
    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}