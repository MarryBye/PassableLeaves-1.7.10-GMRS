package com.marrybye.passableleaves.client;

import net.minecraft.client.gui.GuiScreen;

import com.marrybye.configui.client.GuiConfigScreen;
import com.marrybye.passableleaves.PassableLeaves;

public class PassableConfigScreen extends GuiConfigScreen {

    public PassableConfigScreen(GuiScreen parent) {
        super(parent, PassableLeaves.MODID);
    }
}
