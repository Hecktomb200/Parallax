package dev.hecktomb.parallax.registry;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.SimpleTier;

/**
 * Defines Parallax tool materials.
 */
public final class ParallaxToolTiers {

    public static final Tier ASTRALITE = new SimpleTier(
            // Blocks this tier is considered too weak to mine.
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL,

            // Durability
            900,

            // Mining speed - not really relevant to swords, but required by Tier
            7.0F,

            // Base attack damage bonus
            2.5F,

            // Enchantability
            18,

            // Repair ingredient
            () -> Ingredient.of(ParallaxItems.ASTRALITE_CRYSTAL.get())
    );

    private ParallaxToolTiers() {
    }
}