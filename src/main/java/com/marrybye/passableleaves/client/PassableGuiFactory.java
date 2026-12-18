package com.marrybye.passableleaves.client;

import com.marrybye.mbui.client.MbUiFactory;
import com.marrybye.passableleaves.PassableLeaves;

public class PassableGuiFactory extends MbUiFactory {

    public PassableGuiFactory() {
        super(PassableLeaves.MODID, PassableConfigScreen.class);
    }
}
