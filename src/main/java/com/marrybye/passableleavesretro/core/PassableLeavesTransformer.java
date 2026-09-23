package com.marrybye.passableleavesretro.core;

import net.minecraft.launchwrapper.IClassTransformer;

import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

/**
 * Removes the collision box from every leaf-material block by injecting an early return into
 * {@code net.minecraft.block.Block#getCollisionBoundingBoxFromPool}:
 *
 * <pre>
 *   if (PassableLeavesHooks.isPassable(this)) {
 *       return null;   // null collision box == entities pass straight through
 *   }
 *   ... original body ...
 * </pre>
 *
 * Because {@code BlockLeaves} (and virtually all modded leaf blocks) inherit this method from {@code Block}, patching
 * the base method covers vanilla and modded leaves alike. The runtime {@code onLivingUpdate} handler then re-adds the
 * slowdown / fall-cushion feel that the removed collision used to provide.
 */
public class PassableLeavesTransformer implements IClassTransformer {

    private static final String BLOCK_CLASS = "net.minecraft.block.Block";

    // getCollisionBoundingBoxFromPool(World, int, int, int) -> AxisAlignedBB
    // NOTE: getSelectedBoundingBoxFromPool shares this descriptor, so we must match by NAME too and never by
    // descriptor alone, otherwise leaves would also become un-selectable / un-targetable.
    private static final String COLLISION_MCP = "getCollisionBoundingBoxFromPool";
    private static final String COLLISION_SRG = "func_149668_a";
    private static final String COLLISION_DESC = "(Lnet/minecraft/world/World;III)Lnet/minecraft/util/AxisAlignedBB;";

    private static final String HOOK_OWNER = "com/marrybye/passableleavesretro/common/PassableLeavesHooks";
    private static final String HOOK_NAME = "isPassable";
    private static final String HOOK_DESC = "(Lnet/minecraft/block/Block;)Z";

    @Override
    public byte[] transform(String name, String transformedName, byte[] basicClass) {
        if (basicClass == null || !BLOCK_CLASS.equals(transformedName)) {
            return basicClass;
        }

        ClassNode node = new ClassNode();
        new ClassReader(basicClass).accept(node, ClassReader.EXPAND_FRAMES);

        boolean patched = false;
        for (MethodNode method : node.methods) {
            if (!COLLISION_DESC.equals(method.desc)) {
                continue;
            }
            if (!COLLISION_MCP.equals(method.name) && !COLLISION_SRG.equals(method.name)) {
                continue;
            }
            injectPassableReturn(method);
            patched = true;
            System.out.println("[PassableLeavesRetro] Patched " + method.name + method.desc + " in " + transformedName);
        }

        if (!patched) {
            System.out.println(
                "[PassableLeavesRetro] WARNING: collision method not found in " + transformedName
                    + " - leaves will keep their collision box!");
            return basicClass;
        }

        ClassWriter writer = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        node.accept(writer);
        return writer.toByteArray();
    }

    private void injectPassableReturn(MethodNode method) {
        LabelNode continueLabel = new LabelNode();

        InsnList insns = new InsnList();
        insns.add(new VarInsnNode(Opcodes.ALOAD, 0)); // this (Block)
        insns.add(new MethodInsnNode(Opcodes.INVOKESTATIC, HOOK_OWNER, HOOK_NAME, HOOK_DESC, false));
        insns.add(new JumpInsnNode(Opcodes.IFEQ, continueLabel)); // if !passable -> run original body
        insns.add(new InsnNode(Opcodes.ACONST_NULL));
        insns.add(new InsnNode(Opcodes.ARETURN)); // return null -> no collision box
        insns.add(continueLabel);
        // Explicit stack-map frame for the jump target. Locals == the method parameters, stack empty.
        // Required because Minecraft classes may be recompiled to a class version where frames are mandatory.
        insns.add(
            new FrameNode(
                Opcodes.F_NEW,
                5,
                new Object[] { "net/minecraft/block/Block", "net/minecraft/world/World", Opcodes.INTEGER,
                    Opcodes.INTEGER, Opcodes.INTEGER },
                0,
                new Object[0]));

        method.instructions.insert(insns);
    }
}
