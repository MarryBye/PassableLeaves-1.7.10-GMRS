package com.marrybye.passableleaves.mixins;

import java.util.List;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.marrybye.passableleaves.Config;
import com.marrybye.passableleaves.common.LeafWalking;

/**
 * Removes the collision box from every leaf-material block by short-circuiting
 * {@code Block#getCollisionBoundingBoxFromPool}:
 *
 * <pre>
 *   if (leaves and enabled) {
 *       return null;   // null collision box == entities pass straight through
 *   }
 *   ... original body ...
 * </pre>
 *
 * Because {@code BlockLeaves} (and virtually all modded leaf blocks) inherit this method from {@code Block}, patching
 * the base method covers vanilla and modded leaves alike.
 * {@link com.marrybye.passableleaves.common.LeafBehaviorHandler}
 * then re-adds the slowdown and fall-cushion feel that the removed collision used to provide.
 */
@Mixin(Block.class)
public class MixinBlock {

    @Inject(method = "getCollisionBoundingBoxFromPool", at = @At("HEAD"), cancellable = true)
    private void passableleaves$removeLeafCollision(World world, int x, int y, int z,
        CallbackInfoReturnable<AxisAlignedBB> cir) {
        Block self = (Block) (Object) this;
        if (Config.enabled && self.getMaterial() == Material.leaves) {
            cir.setReturnValue(null);
        }
    }

    /** The box query above knows no entity, so the surface for leather boots is added here. */
    @Inject(method = "addCollisionBoxesToList", at = @At("HEAD"), cancellable = true)
    private void passableleaves$addLeafSurface(World world, int x, int y, int z, AxisAlignedBB mask,
        List<AxisAlignedBB> list, Entity entity, CallbackInfo ci) {
        Block self = (Block) (Object) this;
        if (!Config.enabled || self.getMaterial() != Material.leaves || !LeafWalking.isCarriedBy(entity, self, y)) {
            return;
        }
        AxisAlignedBB box = AxisAlignedBB.getBoundingBox(x, y, z, x + 1, y + 1, z + 1);
        if (mask.intersectsWith(box)) {
            list.add(box);
        }
        ci.cancel();
    }
}
