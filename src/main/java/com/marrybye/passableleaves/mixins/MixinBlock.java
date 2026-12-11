package com.marrybye.passableleaves.mixins;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.marrybye.passableleaves.Config;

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
}
