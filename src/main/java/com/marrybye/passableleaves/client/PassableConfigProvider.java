package com.marrybye.passableleaves.client;

import com.marrybye.mbui.api.MbConfigCategory;
import com.marrybye.mbui.api.MbConfigScreenBuilder;
import com.marrybye.mbui.api.MbConfigScreenProvider;
import com.marrybye.mbui.ui.UiIcons;
import com.marrybye.passableleaves.Config;
import com.marrybye.passableleaves.PassableLeaves;

public class PassableConfigProvider implements MbConfigScreenProvider {

    @Override
    public String getModId() {
        return PassableLeaves.MODID;
    }

    @Override
    public String getTitleKey() {
        return "config.passableleaves.title";
    }

    @Override
    public void build(MbConfigScreenBuilder builder) {
        MbConfigCategory general = builder
            .category("general", "config.passableleaves.category.general", UiIcons.LEAVES);
        builder.bool(
            general,
            "config.passableleaves.enabled",
            "config.passableleaves.enabled.tooltip",
            () -> Config.enabled,
            value -> Config.enabled = value,
            Config.DEFAULT_ENABLED);
        builder.bool(
            general,
            "config.passableleaves.debugLogging",
            "config.passableleaves.debugLogging.tooltip",
            () -> Config.debugLogging,
            value -> Config.debugLogging = value,
            Config.DEFAULT_DEBUG_LOGGING);

        builder.bool(
            general,
            "config.passableleaves.leatherBootsWalk",
            "config.passableleaves.leatherBootsWalk.tooltip",
            () -> Config.leatherBootsWalk,
            value -> Config.leatherBootsWalk = value,
            Config.DEFAULT_LEATHER_BOOTS_WALK);
        builder.integer(
            general,
            "config.passableleaves.trailblazerEnchantmentId",
            "config.passableleaves.trailblazerEnchantmentId.tooltip",
            () -> Config.trailblazerEnchantmentId,
            value -> Config.trailblazerEnchantmentId = value,
            Config.TRAILBLAZER_ID_DEFAULT,
            Config.TRAILBLAZER_ID_MIN,
            Config.TRAILBLAZER_ID_MAX);

        MbConfigCategory feel = builder.category("feel", "config.passableleaves.category.feel", UiIcons.FEATHER);
        builder.decimal(
            feel,
            "config.passableleaves.horizontalDamping",
            "config.passableleaves.horizontalDamping.tooltip",
            () -> (float) Config.horizontalDamping,
            value -> Config.horizontalDamping = value,
            (float) Config.HORIZONTAL_DAMPING_DEFAULT,
            (float) Config.HORIZONTAL_DAMPING_MIN,
            (float) Config.HORIZONTAL_DAMPING_MAX,
            (float) Config.HORIZONTAL_DAMPING_STEP);
        builder.decimal(
            feel,
            "config.passableleaves.verticalDamping",
            "config.passableleaves.verticalDamping.tooltip",
            () -> (float) Config.verticalDamping,
            value -> Config.verticalDamping = value,
            (float) Config.VERTICAL_DAMPING_DEFAULT,
            (float) Config.VERTICAL_DAMPING_MIN,
            (float) Config.VERTICAL_DAMPING_MAX,
            (float) Config.VERTICAL_DAMPING_STEP);
        builder.decimal(
            feel,
            "config.passableleaves.maxFallSpeed",
            "config.passableleaves.maxFallSpeed.tooltip",
            () -> (float) Config.maxFallSpeed,
            value -> Config.maxFallSpeed = value,
            (float) Config.MAX_FALL_SPEED_DEFAULT,
            (float) Config.MAX_FALL_SPEED_MIN,
            (float) Config.MAX_FALL_SPEED_MAX,
            (float) Config.MAX_FALL_SPEED_STEP);
        builder.decimal(
            feel,
            "config.passableleaves.fallDistanceMultiplier",
            "config.passableleaves.fallDistanceMultiplier.tooltip",
            () -> (float) Config.fallDistanceMultiplier,
            value -> Config.fallDistanceMultiplier = value,
            (float) Config.FALL_DISTANCE_MULTIPLIER_DEFAULT,
            (float) Config.FALL_DISTANCE_MULTIPLIER_MIN,
            (float) Config.FALL_DISTANCE_MULTIPLIER_MAX,
            (float) Config.FALL_DISTANCE_MULTIPLIER_STEP);

        MbConfigCategory sound = builder.category("sound", "config.passableleaves.category.sound", UiIcons.NOTEBLOCK);
        builder.integer(
            sound,
            "config.passableleaves.soundIntervalTicks",
            "config.passableleaves.soundIntervalTicks.tooltip",
            () -> Config.soundIntervalTicks,
            value -> Config.soundIntervalTicks = value,
            Config.SOUND_INTERVAL_TICKS_DEFAULT,
            Config.SOUND_INTERVAL_TICKS_MIN,
            Config.SOUND_INTERVAL_TICKS_MAX);
        builder.decimal(
            sound,
            "config.passableleaves.soundVolume",
            "config.passableleaves.soundVolume.tooltip",
            () -> (float) Config.soundVolume,
            value -> Config.soundVolume = value,
            (float) Config.SOUND_VOLUME_DEFAULT,
            (float) Config.SOUND_VOLUME_MIN,
            (float) Config.SOUND_VOLUME_MAX,
            (float) Config.SOUND_VOLUME_STEP);
        builder.decimal(
            sound,
            "config.passableleaves.soundPitch",
            "config.passableleaves.soundPitch.tooltip",
            () -> (float) Config.soundPitch,
            value -> Config.soundPitch = value,
            (float) Config.SOUND_PITCH_DEFAULT,
            (float) Config.SOUND_PITCH_MIN,
            (float) Config.SOUND_PITCH_MAX,
            (float) Config.SOUND_PITCH_STEP);
        builder.decimal(
            sound,
            "config.passableleaves.moveThreshold",
            "config.passableleaves.moveThreshold.tooltip",
            () -> (float) Config.moveThreshold,
            value -> Config.moveThreshold = value,
            (float) Config.MOVE_THRESHOLD_DEFAULT,
            (float) Config.MOVE_THRESHOLD_MIN,
            (float) Config.MOVE_THRESHOLD_MAX,
            (float) Config.MOVE_THRESHOLD_STEP);

        builder.onSave(Config::save);
    }
}
