package com.marrybye.passableleaves.common;

import java.util.WeakHashMap;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.living.LivingEvent.LivingUpdateEvent;

import com.marrybye.passableleaves.Config;
import com.marrybye.passableleaves.PassableLeaves;
import com.marrybye.passableleaves.mixins.AccessorEntityLivingBase;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;

/**
 * Handles everything that happens once an entity is <i>inside</i> a leaf block (collision is removed by the block
 * Mixin):
 * <ul>
 * <li>slows horizontal movement ("pushing through" leaves),</li>
 * <li>caps/damps downward speed and cancels fall damage ("leaves catch you"),</li>
 * <li>plays the vanilla grass footstep sound at a fixed interval while a player walks through leaves.</li>
 * </ul>
 *
 * {@link LivingUpdateEvent} fires at the very start of {@code EntityLivingBase#onUpdate}, just before movement is
 * applied, so the motion values we set here are the ones used for this tick's movement. It runs identically on the
 * client and the server, which keeps the local player in sync (no rubber-banding).
 */
public class LeafBehaviorHandler {

    /** Speed of a ladder after gravity, the one leather boots have in powder snow of modern Minecraft. */
    private static final double CLIMB_SPEED = 0.1176D;

    /** Server-side per-player cooldown so footsteps play every N ticks instead of every tick. */
    private final WeakHashMap<Entity, Integer> lastStepTick = new WeakHashMap<Entity, Integer>();

    @SubscribeEvent
    public void onLivingUpdate(LivingUpdateEvent event) {
        if (!Config.enabled) {
            return;
        }

        EntityLivingBase entity = event.entityLiving;
        if (entity == null || entity.worldObj == null) {
            return;
        }

        if (movesFreely(entity)) {
            return;
        }

        if (!isInsideLeaves(entity)) {
            return;
        }

        // Footstep sound: server side only (broadcasts to nearby clients), players only, while moving horizontally.
        if (!entity.worldObj.isRemote && entity instanceof EntityPlayer) {
            tryPlayFootstep((EntityPlayer) entity);
        }

        // Slow horizontal movement (walking / pushing through leaves).
        double damping = EnchantmentTrailblazer.easeSlowdown(entity, Config.horizontalDamping);
        entity.motionX *= damping;
        entity.motionZ *= damping;

        // Cushion falls: damp and cap downward speed so the leaves "catch" the entity, then cancel fall damage.
        if (entity.motionY < 0.0D) {
            entity.motionY *= Config.verticalDamping;
            if (entity.motionY < -Config.maxFallSpeed) {
                entity.motionY = -Config.maxFallSpeed;
            }
            entity.fallDistance *= (float) Config.fallDistanceMultiplier;
        }

        // Leather boots climb through leaves while the jump key is held.
        if (entity.motionY < CLIMB_SPEED && LeafWalking.canWalkOnLeaves(entity)
            && ((AccessorEntityLivingBase) entity).passableleaves$isJumping()) {
            entity.motionY = CLIMB_SPEED;
        }
    }

    /** Flying players pass leaves at full speed, and so do spectators, whom Et Futurum Requiem gives no clipping. */
    private static boolean movesFreely(EntityLivingBase entity) {
        return entity.noClip || entity instanceof EntityPlayer && ((EntityPlayer) entity).capabilities.isFlying;
    }

    private void tryPlayFootstep(EntityPlayer player) {
        boolean moving = Math.abs(player.motionX) > Config.moveThreshold
            || Math.abs(player.motionZ) > Config.moveThreshold;
        if (!moving) {
            return;
        }

        int now = player.ticksExisted;
        Integer last = lastStepTick.get(player);
        if (last != null && now - last.intValue() < Config.soundIntervalTicks) {
            return;
        }
        lastStepTick.put(player, Integer.valueOf(now));

        PassableLeaves.debug(
            "Playing leaf footstep for {} at ({}, {}, {})",
            player.getCommandSenderName(),
            player.posX,
            player.posY,
            player.posZ);

        // "step.grass" is the vanilla grass footstep sound event (the standard walking-on-grass sound).
        player.worldObj.playSoundEffect(
            player.posX,
            player.posY,
            player.posZ,
            "step.grass",
            (float) Config.soundVolume,
            (float) Config.soundPitch);
    }

    /** @return true if any block overlapping the entity's bounding box uses the leaves material. */
    private boolean isInsideLeaves(Entity entity) {
        AxisAlignedBB box = entity.boundingBox;
        if (box == null) {
            return false;
        }

        World world = entity.worldObj;
        int minX = MathHelper.floor_double(box.minX + 0.001D);
        int maxX = MathHelper.floor_double(box.maxX - 0.001D);
        int minY = MathHelper.floor_double(box.minY + 0.001D);
        int maxY = MathHelper.floor_double(box.maxY - 0.001D);
        int minZ = MathHelper.floor_double(box.minZ + 0.001D);
        int maxZ = MathHelper.floor_double(box.maxZ - 0.001D);

        for (int x = minX; x <= maxX; x++) {
            for (int y = minY; y <= maxY; y++) {
                for (int z = minZ; z <= maxZ; z++) {
                    if (!world.blockExists(x, y, z)) {
                        continue;
                    }
                    Block block = world.getBlock(x, y, z);
                    if (block != null && block.getMaterial() == Material.leaves) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
