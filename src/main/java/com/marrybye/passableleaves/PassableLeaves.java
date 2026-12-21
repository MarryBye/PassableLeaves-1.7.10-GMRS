package com.marrybye.passableleaves;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;

@Mod(
    modid = PassableLeaves.MODID,
    version = Tags.VERSION,
    name = PassableLeaves.NAME,
    guiFactory = "com.marrybye.passableleaves.client.PassableGuiFactory",
    acceptedMinecraftVersions = "[1.7.10]",
    dependencies = "required-after:mbui@[2.1.0,);required-after:unimixins@[0.3.2,)")
public class PassableLeaves {

    public static final String MODID = "passableleaves";
    public static final String NAME = "Passable Leaves";
    public static final Logger LOG = LogManager.getLogger(MODID);

    @SidedProxy(
        clientSide = "com.marrybye.passableleaves.ClientProxy",
        serverSide = "com.marrybye.passableleaves.CommonProxy")
    public static CommonProxy proxy;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        proxy.preInit(event);
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        proxy.init(event);
    }

    /** Writes diagnostic messages only when debug logging is enabled in the config. */
    public static void debug(String message, Object... args) {
        if (Config.debugLogging) {
            LOG.info("[debug] " + message, args);
        }
    }
}
