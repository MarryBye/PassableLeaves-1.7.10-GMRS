package com.marrybye.passableleaves.common;

import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;

import com.marrybye.passableleaves.Config;

/**
 * Leather boots carry their wearer on top of leaves, by the rules powder snow has in modern Minecraft: leaves are solid
 * only from above, and sneaking or a long fall goes through them.
 */
public final class LeafWalking {

    private static final int BOOTS_SLOT = 1;
    private static final float MAX_CARRIED_FALL = 2.5F;
    private static final double EPSILON = 1.0E-5D;

    private LeafWalking() {}

    public static boolean canWalkOnLeaves(Entity entity) {
        if (!Config.leatherBootsWalk || !(entity instanceof EntityLivingBase)) {
            return false;
        }
        ItemStack boots = ((EntityLivingBase) entity).getEquipmentInSlot(BOOTS_SLOT);
        return boots != null && boots.getItem() == Items.leather_boots;
    }

    /** @return true if the leaf block at this height is solid for the entity. */
    public static boolean isCarriedBy(Entity entity, Block block, int y) {
        return entity != null && entity.boundingBox.minY >= y + 1.0D - EPSILON
            && entity.fallDistance <= MAX_CARRIED_FALL
            && !entity.isSneaking()
            && isFullCube(block)
            && canWalkOnLeaves(entity);
    }

    /** Leaf piles and other flat leaf blocks have no surface to stand on. */
    private static boolean isFullCube(Block block) {
        return block.getBlockBoundsMinX() <= 0.0D && block.getBlockBoundsMinY() <= 0.0D
            && block.getBlockBoundsMinZ() <= 0.0D
            && block.getBlockBoundsMaxX() >= 1.0D
            && block.getBlockBoundsMaxY() >= 1.0D
            && block.getBlockBoundsMaxZ() >= 1.0D;
    }
}
