package com.marrybye.passableleaves;

import java.io.File;

import net.minecraft.enchantment.Enchantment;
import net.minecraftforge.common.config.Configuration;

import com.marrybye.passableleaves.common.EnchantmentTrailblazer;

public final class Config {

    private static final String CATEGORY = Configuration.CATEGORY_GENERAL;

    public static final boolean DEFAULT_ENABLED = true;
    public static final boolean DEFAULT_DEBUG_LOGGING = false;

    public static final double HORIZONTAL_DAMPING_DEFAULT = 0.6D;
    public static final double HORIZONTAL_DAMPING_MIN = 0.0D;
    public static final double HORIZONTAL_DAMPING_MAX = 1.0D;
    public static final double HORIZONTAL_DAMPING_STEP = 0.05D;

    public static final double VERTICAL_DAMPING_DEFAULT = 0.6D;
    public static final double VERTICAL_DAMPING_MIN = 0.0D;
    public static final double VERTICAL_DAMPING_MAX = 1.0D;
    public static final double VERTICAL_DAMPING_STEP = 0.05D;

    public static final double MAX_FALL_SPEED_DEFAULT = 0.15D;
    public static final double MAX_FALL_SPEED_MIN = 0.0D;
    public static final double MAX_FALL_SPEED_MAX = 0.5D;
    public static final double MAX_FALL_SPEED_STEP = 0.01D;

    public static final double FALL_DISTANCE_MULTIPLIER_DEFAULT = 0.0D;
    public static final double FALL_DISTANCE_MULTIPLIER_MIN = 0.0D;
    public static final double FALL_DISTANCE_MULTIPLIER_MAX = 1.0D;
    public static final double FALL_DISTANCE_MULTIPLIER_STEP = 0.05D;

    public static final int SOUND_INTERVAL_TICKS_DEFAULT = 6;
    public static final int SOUND_INTERVAL_TICKS_MIN = 1;
    public static final int SOUND_INTERVAL_TICKS_MAX = 200;

    public static final double SOUND_VOLUME_DEFAULT = 0.15D;
    public static final double SOUND_VOLUME_MIN = 0.0D;
    public static final double SOUND_VOLUME_MAX = 1.0D;
    public static final double SOUND_VOLUME_STEP = 0.01D;

    public static final double SOUND_PITCH_DEFAULT = 0.8D;
    public static final double SOUND_PITCH_MIN = 0.5D;
    public static final double SOUND_PITCH_MAX = 2.0D;
    public static final double SOUND_PITCH_STEP = 0.05D;

    public static final double MOVE_THRESHOLD_DEFAULT = 0.02D;
    public static final double MOVE_THRESHOLD_MIN = 0.0D;
    public static final double MOVE_THRESHOLD_MAX = 0.2D;
    public static final double MOVE_THRESHOLD_STEP = 0.01D;

    public static final boolean DEFAULT_LEATHER_BOOTS_WALK = true;

    public static final int TRAILBLAZER_ID_DEFAULT = EnchantmentTrailblazer.DEFAULT_ID;
    public static final int TRAILBLAZER_ID_MIN = -1;
    public static final int TRAILBLAZER_ID_MAX = Enchantment.enchantmentsList.length - 1;

    private static final String ENABLED_DESCRIPTION = "Master switch. When true, leaves lose collision and slow/cushion entities.";
    private static final String DEBUG_LOGGING_DESCRIPTION = "Write diagnostic messages to the log (off by default).";
    private static final String HORIZONTAL_DAMPING_DESCRIPTION = "Horizontal motion multiplier applied every tick an entity is inside leaves (0..1, lower = slower).";
    private static final String VERTICAL_DAMPING_DESCRIPTION = "Downward motion multiplier applied while sinking through leaves (0..1).";
    private static final String MAX_FALL_SPEED_DESCRIPTION = "Maximum downward speed (blocks/tick) while inside leaves. Caps fall speed so leaves 'catch' you.";
    private static final String FALL_DISTANCE_MULTIPLIER_DESCRIPTION = "Fall distance multiplier applied each tick inside leaves. 0 = no fall damage from leaf-broken falls.";
    private static final String SOUND_INTERVAL_TICKS_DESCRIPTION = "Ticks between footstep sounds while walking through leaves. 20 ticks = 1 second (6 = 0.3s).";
    private static final String SOUND_VOLUME_DESCRIPTION = "Volume of the grass footstep sound played while walking through leaves.";
    private static final String SOUND_PITCH_DESCRIPTION = "Pitch of the grass footstep sound.";
    private static final String MOVE_THRESHOLD_DESCRIPTION = "Minimum horizontal speed (blocks/tick) required to play the footstep sound.";

    private static final String LEATHER_BOOTS_WALK_DESCRIPTION = "Leather boots let their wearer walk on top of leaves. Sneaking or a long fall still goes through.";
    private static final String TRAILBLAZER_ID_DESCRIPTION = "Id of the Trailblazer enchantment, needs a restart. -1 = off. A taken id is replaced by a free one. Must be the same on the server and its clients.";

    private static Configuration configuration;

    /** Master switch. When true, leaves lose their collision box and slow/cushion entities. */
    public static boolean enabled = DEFAULT_ENABLED;
    /** Write diagnostic messages to the log (off by default). */
    public static boolean debugLogging = DEFAULT_DEBUG_LOGGING;

    /** Horizontal motion multiplier applied every tick an entity is inside leaves (0..1, lower = slower). */
    public static double horizontalDamping = HORIZONTAL_DAMPING_DEFAULT;

    /** Downward motion multiplier applied while sinking through leaves (0..1). */
    public static double verticalDamping = VERTICAL_DAMPING_DEFAULT;

    /** Maximum downward speed (blocks/tick) while inside leaves. Caps fall speed so leaves "catch" you. */
    public static double maxFallSpeed = MAX_FALL_SPEED_DEFAULT;

    /** Fall distance multiplier applied each tick inside leaves. 0 = no fall damage from leaf-broken falls. */
    public static double fallDistanceMultiplier = FALL_DISTANCE_MULTIPLIER_DEFAULT;

    /** Ticks between footstep sounds while walking through leaves. 20 ticks = 1 second (6 = 0.3s). */
    public static int soundIntervalTicks = SOUND_INTERVAL_TICKS_DEFAULT;

    /** Volume of the grass footstep sound played while walking through leaves. */
    public static double soundVolume = SOUND_VOLUME_DEFAULT;

    /** Pitch of the grass footstep sound. */
    public static double soundPitch = SOUND_PITCH_DEFAULT;

    /** Minimum horizontal speed (blocks/tick) required to play the footstep sound. */
    public static double moveThreshold = MOVE_THRESHOLD_DEFAULT;

    /** Leather boots let their wearer walk on top of leaves. */
    public static boolean leatherBootsWalk = DEFAULT_LEATHER_BOOTS_WALK;

    /** Id of the Trailblazer enchantment, -1 turns it off. */
    public static int trailblazerEnchantmentId = TRAILBLAZER_ID_DEFAULT;

    private Config() {}

    public static void synchronizeConfiguration(File configFile) {
        configuration = new Configuration(configFile);

        enabled = configuration.getBoolean("enabled", CATEGORY, DEFAULT_ENABLED, ENABLED_DESCRIPTION);
        debugLogging = configuration
            .getBoolean("debugLogging", CATEGORY, DEFAULT_DEBUG_LOGGING, DEBUG_LOGGING_DESCRIPTION);

        horizontalDamping = readClampedDouble(
            "horizontalDamping",
            HORIZONTAL_DAMPING_DEFAULT,
            HORIZONTAL_DAMPING_MIN,
            HORIZONTAL_DAMPING_MAX,
            HORIZONTAL_DAMPING_DESCRIPTION);
        verticalDamping = readClampedDouble(
            "verticalDamping",
            VERTICAL_DAMPING_DEFAULT,
            VERTICAL_DAMPING_MIN,
            VERTICAL_DAMPING_MAX,
            VERTICAL_DAMPING_DESCRIPTION);
        maxFallSpeed = readClampedDouble(
            "maxFallSpeed",
            MAX_FALL_SPEED_DEFAULT,
            MAX_FALL_SPEED_MIN,
            MAX_FALL_SPEED_MAX,
            MAX_FALL_SPEED_DESCRIPTION);
        fallDistanceMultiplier = readClampedDouble(
            "fallDistanceMultiplier",
            FALL_DISTANCE_MULTIPLIER_DEFAULT,
            FALL_DISTANCE_MULTIPLIER_MIN,
            FALL_DISTANCE_MULTIPLIER_MAX,
            FALL_DISTANCE_MULTIPLIER_DESCRIPTION);
        soundIntervalTicks = configuration.getInt(
            "soundIntervalTicks",
            CATEGORY,
            SOUND_INTERVAL_TICKS_DEFAULT,
            SOUND_INTERVAL_TICKS_MIN,
            SOUND_INTERVAL_TICKS_MAX,
            SOUND_INTERVAL_TICKS_DESCRIPTION);
        soundVolume = readClampedDouble(
            "soundVolume",
            SOUND_VOLUME_DEFAULT,
            SOUND_VOLUME_MIN,
            SOUND_VOLUME_MAX,
            SOUND_VOLUME_DESCRIPTION);
        soundPitch = readClampedDouble(
            "soundPitch",
            SOUND_PITCH_DEFAULT,
            SOUND_PITCH_MIN,
            SOUND_PITCH_MAX,
            SOUND_PITCH_DESCRIPTION);
        moveThreshold = readClampedDouble(
            "moveThreshold",
            MOVE_THRESHOLD_DEFAULT,
            MOVE_THRESHOLD_MIN,
            MOVE_THRESHOLD_MAX,
            MOVE_THRESHOLD_DESCRIPTION);

        leatherBootsWalk = configuration
            .getBoolean("leatherBootsWalk", CATEGORY, DEFAULT_LEATHER_BOOTS_WALK, LEATHER_BOOTS_WALK_DESCRIPTION);
        trailblazerEnchantmentId = configuration.getInt(
            "trailblazerEnchantmentId",
            CATEGORY,
            TRAILBLAZER_ID_DEFAULT,
            TRAILBLAZER_ID_MIN,
            TRAILBLAZER_ID_MAX,
            TRAILBLAZER_ID_DESCRIPTION);

        if (configuration.hasChanged()) {
            configuration.save();
        }
        PassableLeaves.debug(
            "Loaded configuration: enabled={}, debugLogging={}, horizontalDamping={}, verticalDamping={}, maxFallSpeed={}, "
                + "fallDistanceMultiplier={}, soundIntervalTicks={}, soundVolume={}, soundPitch={}, moveThreshold={}, "
                + "leatherBootsWalk={}, trailblazerEnchantmentId={}",
            enabled,
            debugLogging,
            horizontalDamping,
            verticalDamping,
            maxFallSpeed,
            fallDistanceMultiplier,
            soundIntervalTicks,
            soundVolume,
            soundPitch,
            moveThreshold,
            leatherBootsWalk,
            trailblazerEnchantmentId);
    }

    public static void save() {
        if (configuration == null) {
            return;
        }

        writeBoolean("enabled", DEFAULT_ENABLED, ENABLED_DESCRIPTION, enabled);
        writeBoolean("debugLogging", DEFAULT_DEBUG_LOGGING, DEBUG_LOGGING_DESCRIPTION, debugLogging);
        writeDouble("horizontalDamping", HORIZONTAL_DAMPING_DEFAULT, HORIZONTAL_DAMPING_DESCRIPTION, horizontalDamping);
        writeDouble("verticalDamping", VERTICAL_DAMPING_DEFAULT, VERTICAL_DAMPING_DESCRIPTION, verticalDamping);
        writeDouble("maxFallSpeed", MAX_FALL_SPEED_DEFAULT, MAX_FALL_SPEED_DESCRIPTION, maxFallSpeed);
        writeDouble(
            "fallDistanceMultiplier",
            FALL_DISTANCE_MULTIPLIER_DEFAULT,
            FALL_DISTANCE_MULTIPLIER_DESCRIPTION,
            fallDistanceMultiplier);
        writeInt(
            "soundIntervalTicks",
            SOUND_INTERVAL_TICKS_DEFAULT,
            SOUND_INTERVAL_TICKS_DESCRIPTION,
            soundIntervalTicks);
        writeDouble("soundVolume", SOUND_VOLUME_DEFAULT, SOUND_VOLUME_DESCRIPTION, soundVolume);
        writeDouble("soundPitch", SOUND_PITCH_DEFAULT, SOUND_PITCH_DESCRIPTION, soundPitch);
        writeDouble("moveThreshold", MOVE_THRESHOLD_DEFAULT, MOVE_THRESHOLD_DESCRIPTION, moveThreshold);
        writeBoolean("leatherBootsWalk", DEFAULT_LEATHER_BOOTS_WALK, LEATHER_BOOTS_WALK_DESCRIPTION, leatherBootsWalk);
        writeInt(
            "trailblazerEnchantmentId",
            TRAILBLAZER_ID_DEFAULT,
            TRAILBLAZER_ID_DESCRIPTION,
            trailblazerEnchantmentId);

        configuration.save();
        PassableLeaves.debug("Saved configuration.");
    }

    private static double readClampedDouble(String key, double defaultValue, double minValue, double maxValue,
        String description) {
        double value = configuration.get(CATEGORY, key, defaultValue, description)
            .getDouble();
        if (value < minValue) {
            return minValue;
        }
        if (value > maxValue) {
            return maxValue;
        }
        return value;
    }

    private static void writeBoolean(String key, boolean defaultValue, String description, boolean value) {
        configuration.get(CATEGORY, key, defaultValue, description)
            .set(value);
    }

    private static void writeDouble(String key, double defaultValue, String description, double value) {
        configuration.get(CATEGORY, key, defaultValue, description)
            .set(value);
    }

    private static void writeInt(String key, int defaultValue, String description, int value) {
        configuration.get(CATEGORY, key, defaultValue, description)
            .set(value);
    }
}
