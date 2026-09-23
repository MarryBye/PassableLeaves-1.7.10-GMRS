package com.marrybye.passableleavesretro.common;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;

import com.marrybye.passableleavesretro.Config;

/**
 * Runtime hook invoked from bytecode injected into {@code net.minecraft.block.Block#getCollisionBoundingBoxFromPool}.
 *
 * <p>
 * This class deliberately lives in a package that is <b>not</b> listed in the core plugin's
 * {@code @TransformerExclusions}, so the FML deobfuscation remapper rewrites its {@code getMaterial()} /
 * {@code Material.leaves} references to whatever names the current runtime uses (SRG in production, MCP in a dev
 * workspace). The ASM transformer itself must stay excluded (it only touches launchwrapper/ASM), but the hook must
 * be remapped like ordinary mod code.
 */
public final class PassableLeavesHooks {

    private PassableLeavesHooks() {}

    /**
     * @param block the block whose collision box is being queried
     * @return {@code true} if this block should report no collision box (i.e. it is a leaf block and the feature is on)
     */
    public static boolean isPassable(Block block) {
        return Config.enabled && block != null && block.getMaterial() == Material.leaves;
    }
}
