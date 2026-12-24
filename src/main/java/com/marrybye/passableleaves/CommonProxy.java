package com.marrybye.passableleaves;

import net.minecraftforge.common.MinecraftForge;

import com.marrybye.passableleaves.common.EnchantmentTrailblazer;
import com.marrybye.passableleaves.common.LeafBehaviorHandler;

import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;

public class CommonProxy {

    // preInit: read the config before anything else touches it.
    public void preInit(FMLPreInitializationEvent event) {
        Config.synchronizeConfiguration(event.getSuggestedConfigurationFile());
        EnchantmentTrailblazer.register(Config.trailblazerEnchantmentId);
    }

    // init: register the handler that slows/cushions entities and plays footstep sounds in leaves.
    // The mixin that strips leaf collision is applied by UniMixins before Forge starts.
    public void init(FMLInitializationEvent event) {
        EnchantmentTrailblazer.resolve();
        MinecraftForge.EVENT_BUS.register(new LeafBehaviorHandler());
        PassableLeaves.LOG.info("Leaf behaviour handler registered.");
    }
}
