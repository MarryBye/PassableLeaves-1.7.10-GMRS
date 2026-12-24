package com.marrybye.passableleaves.mixins;

import net.minecraft.block.BlockSnow;
import net.minecraft.block.material.Material;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.marrybye.passableleaves.Config;

/**
 * A single snow layer has a collision box of zero height that still stops anything falling onto it, so it would carry
 * entities above passable leaves. Thicker snow stays solid.
 */
@Mixin(BlockSnow.class)
public class MixinBlockSnow {

    @Inject(method = "getCollisionBoundingBoxFromPool", at = @At("HEAD"), cancellable = true)
    private void passableleaves$removeThinSnowCollision(World world, int x, int y, int z,
        CallbackInfoReturnable<AxisAlignedBB> cir) {
        if (Config.enabled && (world.getBlockMetadata(x, y, z) & 7) == 0
            && world.getBlock(x, y - 1, z)
                .getMaterial() == Material.leaves) {
            cir.setReturnValue(null);
        }
    }
}
