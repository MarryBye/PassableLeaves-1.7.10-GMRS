package com.marrybye.passableleavesretro;

import java.io.File;

import net.minecraftforge.common.config.Configuration;

public class Config {

    /** Master switch. When true, leaves lose their collision box and slow/cushion entities. */
    public static boolean enabled = true;

    /** Horizontal motion multiplier applied every tick an entity is inside leaves (0..1, lower = slower). */
    public static double horizontalDamping = 0.6D;

    /** Downward motion multiplier applied while sinking through leaves (0..1). */
    public static double verticalDamping = 0.6D;

    /** Maximum downward speed (blocks/tick) while inside leaves. Caps fall speed so leaves "catch" you. */
    public static double maxFallSpeed = 0.15D;

    /** Fall distance multiplier applied each tick inside leaves. 0 = no fall damage from leaf-broken falls. */
    public static double fallDistanceMultiplier = 0.0D;

    /** Ticks between footstep sounds while walking through leaves. 20 ticks = 1 second (6 = 0.3s). */
    public static int soundIntervalTicks = 6;

    /** Volume of the grass footstep sound played while walking through leaves. */
    public static double soundVolume = 0.15D;

    /** Pitch of the grass footstep sound. */
    public static double soundPitch = 0.8D;

    /** Minimum horizontal speed (blocks/tick) required to play the footstep sound. */
    public static double moveThreshold = 0.02D;

    public static void synchronizeConfiguration(File configFile) {
        Configuration cfg = new Configuration(configFile);

        enabled = cfg.getBoolean(
            "enabled",
            Configuration.CATEGORY_GENERAL,
            enabled,
            "Master switch. When true, leaves lose collision and slow/cushion entities.");

        horizontalDamping = cfg
            .get(
                Configuration.CATEGORY_GENERAL,
                "horizontalDamping",
                horizontalDamping,
                "Horizontal motion multiplier applied every tick an entity is inside leaves (0..1, lower = slower).")
            .getDouble();

        verticalDamping = cfg
            .get(
                Configuration.CATEGORY_GENERAL,
                "verticalDamping",
                verticalDamping,
                "Downward motion multiplier applied while sinking through leaves (0..1).")
            .getDouble();

        maxFallSpeed = cfg
            .get(
                Configuration.CATEGORY_GENERAL,
                "maxFallSpeed",
                maxFallSpeed,
                "Maximum downward speed (blocks/tick) while inside leaves. Caps fall speed so leaves 'catch' you.")
            .getDouble();

        fallDistanceMultiplier = cfg
            .get(
                Configuration.CATEGORY_GENERAL,
                "fallDistanceMultiplier",
                fallDistanceMultiplier,
                "Fall distance multiplier applied each tick inside leaves. 0 = no fall damage from leaf-broken falls.")
            .getDouble();

        soundIntervalTicks = cfg.getInt(
            "soundIntervalTicks",
            Configuration.CATEGORY_GENERAL,
            soundIntervalTicks,
            1,
            200,
            "Ticks between footstep sounds while walking through leaves. 20 ticks = 1 second (6 = 0.3s).");

        soundVolume = cfg
            .get(
                Configuration.CATEGORY_GENERAL,
                "soundVolume",
                soundVolume,
                "Volume of the grass footstep sound played while walking through leaves.")
            .getDouble();

        soundPitch = cfg
            .get(Configuration.CATEGORY_GENERAL, "soundPitch", soundPitch, "Pitch of the grass footstep sound.")
            .getDouble();

        moveThreshold = cfg
            .get(
                Configuration.CATEGORY_GENERAL,
                "moveThreshold",
                moveThreshold,
                "Minimum horizontal speed (blocks/tick) required to play the footstep sound.")
            .getDouble();

        if (cfg.hasChanged()) {
            cfg.save();
        }
    }
}
