package com.marrybye.passableleaves.client;

import com.marrybye.configui.client.ConfigUiFactory;
import com.marrybye.passableleaves.PassableLeaves;

public class PassableGuiFactory extends ConfigUiFactory {

    public PassableGuiFactory() {
        super(PassableLeaves.MODID, PassableConfigScreen.class);
    }
}
