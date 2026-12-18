package com.marrybye.passableleaves.client;

import net.minecraft.client.gui.GuiScreen;

import com.marrybye.mbui.client.MbConfigScreen;
import com.marrybye.passableleaves.PassableLeaves;

public class PassableConfigScreen extends MbConfigScreen {

    public PassableConfigScreen(GuiScreen parent) {
        super(parent, PassableLeaves.MODID);
    }
}
