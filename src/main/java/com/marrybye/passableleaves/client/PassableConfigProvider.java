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
            true);
        builder.bool(
            general,
            "config.passableleaves.debugLogging",
            "config.passableleaves.debugLogging.tooltip",
            () -> Config.debugLogging,
            value -> Config.debugLogging = value,
            false);

        MbConfigCategory feel = builder.category("feel", "config.passableleaves.category.feel", UiIcons.FEATHER);
        builder.decimal(
            feel,
            "config.passableleaves.horizontalDamping",
            "config.passableleaves.horizontalDamping.tooltip",
            () -> (float) Config.horizontalDamping,
            value -> Config.horizontalDamping = value,
            0.6F,
            0.0F,
            1.0F,
            0.05F);
        builder.decimal(
            feel,
            "config.passableleaves.verticalDamping",
            "config.passableleaves.verticalDamping.tooltip",
            () -> (float) Config.verticalDamping,
            value -> Config.verticalDamping = value,
            0.6F,
            0.0F,
            1.0F,
            0.05F);
        builder.decimal(
            feel,
            "config.passableleaves.maxFallSpeed",
            "config.passableleaves.maxFallSpeed.tooltip",
            () -> (float) Config.maxFallSpeed,
            value -> Config.maxFallSpeed = value,
            0.15F,
            0.0F,
            0.5F,
            0.01F);
        builder.decimal(
            feel,
            "config.passableleaves.fallDistanceMultiplier",
            "config.passableleaves.fallDistanceMultiplier.tooltip",
            () -> (float) Config.fallDistanceMultiplier,
            value -> Config.fallDistanceMultiplier = value,
            0.0F,
            0.0F,
            1.0F,
            0.05F);

        MbConfigCategory sound = builder.category("sound", "config.passableleaves.category.sound", UiIcons.NOTEBLOCK);
        builder.integer(
            sound,
            "config.passableleaves.soundIntervalTicks",
            "config.passableleaves.soundIntervalTicks.tooltip",
            () -> Config.soundIntervalTicks,
            value -> Config.soundIntervalTicks = value,
            6,
            1,
            200);
        builder.decimal(
            sound,
            "config.passableleaves.soundVolume",
            "config.passableleaves.soundVolume.tooltip",
            () -> (float) Config.soundVolume,
            value -> Config.soundVolume = value,
            0.15F,
            0.0F,
            1.0F,
            0.01F);
        builder.decimal(
            sound,
            "config.passableleaves.soundPitch",
            "config.passableleaves.soundPitch.tooltip",
            () -> (float) Config.soundPitch,
            value -> Config.soundPitch = value,
            0.8F,
            0.5F,
            2.0F,
            0.05F);
        builder.decimal(
            sound,
            "config.passableleaves.moveThreshold",
            "config.passableleaves.moveThreshold.tooltip",
            () -> (float) Config.moveThreshold,
            value -> Config.moveThreshold = value,
            0.02F,
            0.0F,
            0.2F,
            0.01F);

        builder.onSave(Config::save);
    }
}
