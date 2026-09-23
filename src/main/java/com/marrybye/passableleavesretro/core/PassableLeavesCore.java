package com.marrybye.passableleavesretro.core;

import java.util.Map;

import cpw.mods.fml.relauncher.IFMLLoadingPlugin;
import cpw.mods.fml.relauncher.IFMLLoadingPlugin.MCVersion;
import cpw.mods.fml.relauncher.IFMLLoadingPlugin.Name;
import cpw.mods.fml.relauncher.IFMLLoadingPlugin.SortingIndex;
import cpw.mods.fml.relauncher.IFMLLoadingPlugin.TransformerExclusions;

/**
 * FML core plugin entry point. Registered automatically via the {@code FMLCorePlugin} manifest attribute, which the
 * GTNH buildscript wires up from the {@code coreModClass} property in {@code gradle.properties}.
 *
 * <p>
 * Only this {@code core} package is excluded from transformation: it references nothing but launchwrapper/ASM and
 * must load before the transform pipeline is fully set up. Everything under {@code common} (including the hook the
 * injected bytecode calls) is intentionally left transformable so it is remapped normally.
 */
@Name("PassableLeavesRetroCore")
@MCVersion("1.7.10")
@SortingIndex(1001) // run AFTER FML's deobfuscation transformer (1000) so we match already-mapped names
@TransformerExclusions({ "com.marrybye.passableleavesretro.core" })
public class PassableLeavesCore implements IFMLLoadingPlugin {

    @Override
    public String[] getASMTransformerClass() {
        return new String[] { "com.marrybye.passableleavesretro.core.PassableLeavesTransformer" };
    }

    @Override
    public String getModContainerClass() {
        return null;
    }

    @Override
    public String getSetupClass() {
        return null;
    }

    @Override
    public void injectData(Map<String, Object> data) {
        // No injected data required.
    }

    @Override
    public String getAccessTransformerClass() {
        return null;
    }
}
