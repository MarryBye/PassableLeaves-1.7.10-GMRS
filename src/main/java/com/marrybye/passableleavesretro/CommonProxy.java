package com.marrybye.passableleavesretro;

import net.minecraftforge.common.MinecraftForge;

import com.marrybye.passableleavesretro.common.LeafBehaviorHandler;

import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.event.FMLServerStartingEvent;

public class CommonProxy {

    // preInit: read the config before anything else touches it.
    public void preInit(FMLPreInitializationEvent event) {
        Config.synchronizeConfiguration(event.getSuggestedConfigurationFile());
    }

    // init: register the handler that slows/cushions entities and plays footstep sounds in leaves.
    // (The coremod that strips leaf collision is loaded separately, before Forge, by the FML core plugin.)
    public void init(FMLInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(new LeafBehaviorHandler());
        PassableLeavesRetro.LOG.info("Passable Leaves Retro: leaf behaviour handler registered.");
    }

    public void postInit(FMLPostInitializationEvent event) {}

    public void serverStarting(FMLServerStartingEvent event) {}
}
