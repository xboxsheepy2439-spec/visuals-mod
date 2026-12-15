package com.example.visualsmod.modules.impl;

import com.example.visualsmod.modules.Module;
import com.example.visualsmod.modules.ModuleCategory;

/**
 * Wind ambience sound you can turn off and on.
 */
public class WindAmbienceModule extends Module {
    public WindAmbienceModule() {
        super("Wind Ambience", "Adds wind ambience to Minecraft.", ModuleCategory.SOUND);
        setSetting("volume", 0.5f);
        setSetting("enabled", false);
    }

    public float getVolume() { return ((Number) getSetting("volume", 0.5f)).floatValue(); }

    @Override
    public void onRenderTick(float partialTicks) {}

    @Override
    public void onKeyPress() {}
}
