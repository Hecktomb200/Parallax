package dev.hecktomb.parallax.content.item;

import dev.hecktomb.parallax.registry.ParallaxDataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.server.level.ServerLevel;

import java.util.List;

/**
 * The first Astralite weapon.
 *
 * Successful attacks build Astral Charge inside the weapon.
 */
public class AstraliteBladeItem extends SwordItem {

    public static final int MAX_CHARGE = 100;
    public static final int CHARGE_PER_HIT = 10;
    public static final int PULSE_COST = 50;
    public static final int PULSE_COOLDOWN_TICKS = 60;
    public static final double PULSE_RANGE = 7.0D;
    public static final float PULSE_DAMAGE = 6.0F;
    public static final double PULSE_KNOCKBACK = 1.2D;

    public AstraliteBladeItem(Tier tier, Properties properties) {
        super(tier, properties);
    }

    /**
     * Called after this item successfully damages a living entity.
     */
    @Override
    public boolean hurtEnemy(
            ItemStack stack,
            LivingEntity target,
            LivingEntity attacker
    ) {
        addCharge(stack, CHARGE_PER_HIT);

        return super.hurtEnemy(stack, target, attacker);
    }

    /**
     * Reads the current charge from this specific ItemStack.
     */
    public static int getCharge(ItemStack stack) {
        return stack.getOrDefault(
                ParallaxDataComponents.ASTRAL_CHARGE.get(),
                0
        );
    }

    /**
     * Changes the current charge while preventing it from exceeding the
     * permitted range.
     */
    public static void setCharge(ItemStack stack, int charge) {
        int clampedCharge = Math.max(0, Math.min(MAX_CHARGE, charge));

        stack.set(
                ParallaxDataComponents.ASTRAL_CHARGE.get(),
                clampedCharge
        );
    }

    public static void addCharge(ItemStack stack, int amount) {
        setCharge(stack, getCharge(stack) + amount);
    }

    @Override
    public void appendHoverText(
            ItemStack stack,
            TooltipContext context,
            List<Component> tooltipComponents,
            TooltipFlag tooltipFlag
    ) {
        super.appendHoverText(
                stack,
                context,
                tooltipComponents,
                tooltipFlag
        );

        tooltipComponents.add(
                Component.translatable(
                        "tooltip.parallax.astralite_blade_ability"
                )
        );

        tooltipComponents.add(
                Component.translatable(
                        "tooltip.parallax.astral_charge",
                        getCharge(stack),
                        MAX_CHARGE
                )
        );
    }

    @Override
    public InteractionResultHolder<ItemStack> use(
            Level level,
            Player player,
            InteractionHand hand
    ) {
        ItemStack stack = player.getItemInHand(hand);

        if (getCharge(stack) < PULSE_COST) {
            return InteractionResultHolder.pass(stack);
        }

        if (player.getCooldowns().isOnCooldown(this)) {
            return InteractionResultHolder.pass(stack);
        }

        if (!level.isClientSide) {
            performAstralPulse(level, player);

            setCharge(stack, getCharge(stack) - PULSE_COST);

            player.getCooldowns().addCooldown(
                    this,
                    PULSE_COOLDOWN_TICKS
            );
        }

        return InteractionResultHolder.sidedSuccess(
                stack,
                level.isClientSide
        );
    }

    private void performAstralPulse(Level level, Player player) {
        Vec3 look = player.getLookAngle();

        Vec3 center = player.position()
                .add(0.0D, player.getEyeHeight() * 0.75D, 0.0D)
                .add(look.scale(PULSE_RANGE / 2.0D));

        AABB area = new AABB(
                center.x - PULSE_RANGE / 2.0D,
                center.y - 2.0D,
                center.z - PULSE_RANGE / 2.0D,
                center.x + PULSE_RANGE / 2.0D,
                center.y + 2.0D,
                center.z + PULSE_RANGE / 2.0D
        );

        List<LivingEntity> targets = level.getEntitiesOfClass(
                LivingEntity.class,
                area,
                entity -> entity != player
        );

        for (LivingEntity target : targets) {
            Vec3 toTarget = target.getEyePosition()
                    .subtract(player.getEyePosition());

            double distance = toTarget.length();

            if (distance == 0 || distance > PULSE_RANGE) {
                continue;
            }

            Vec3 directionToTarget = toTarget.normalize();

            double facing = look.dot(directionToTarget);

            // About a 45-degree cone in front of the player.
            if (facing < 0.70D) {
                continue;
            }

            target.hurt(
                    level.damageSources().playerAttack(player),
                    PULSE_DAMAGE
            );

            target.push(
                    directionToTarget.x * PULSE_KNOCKBACK,
                    0.25D,
                    directionToTarget.z * PULSE_KNOCKBACK
            );
        }

        playPulseEffects(level, player);
    }

    private void playPulseEffects(Level level, Player player) {
        level.playSound(
                null,
                player.getX(),
                player.getY(),
                player.getZ(),
                SoundEvents.AMETHYST_BLOCK_CHIME,
                SoundSource.PLAYERS,
                1.0F,
                0.7F
        );

        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }

        // Flatten the look direction so the slash stays horizontal.
        Vec3 look = player.getLookAngle();
        Vec3 forward = new Vec3(look.x, 0.0D, look.z);

        if (forward.lengthSqr() < 0.0001D) {
            forward = new Vec3(0.0D, 0.0D, 1.0D);
        } else {
            forward = forward.normalize();
        }

        // Vector pointing to the player's right.
        Vec3 right = new Vec3(-forward.z, 0.0D, forward.x).normalize();

        // Position the wave a few blocks in front of the player.
        Vec3 center = player.position()
                .add(0.0D, 1.1D, 0.0D)
                .add(forward.scale(3.75D));

        double width = 2.7D;
        double depth = 0.45D;

        for (int degrees = -60; degrees <= 60; degrees += 5) {
            double radians = Math.toRadians(degrees);

            double sideOffset = Math.sin(radians) * width;

            // Shallower curve than before.
            double forwardOffset =
                    (Math.cos(radians) - 1.0D) * depth;

            Vec3 outerPos = center
                    .add(right.scale(sideOffset))
                    .add(forward.scale(forwardOffset))
                    .add(0.0D, 0.05D, 0.0D);

            Vec3 innerPos = center
                    .add(right.scale(sideOffset * 0.88D))
                    .add(forward.scale((forwardOffset * 0.75D) - 0.08D))
                    .add(0.0D, -0.04D, 0.0D);

            serverLevel.sendParticles(
                    ParticleTypes.END_ROD,
                    outerPos.x,
                    outerPos.y,
                    outerPos.z,
                    1,
                    0.0D,
                    0.0D,
                    0.0D,
                    0.0D
            );

            serverLevel.sendParticles(
                    ParticleTypes.WITCH,
                    innerPos.x,
                    innerPos.y,
                    innerPos.z,
                    1,
                    0.0D,
                    0.0D,
                    0.0D,
                    0.0D
            );
        }
    }

}