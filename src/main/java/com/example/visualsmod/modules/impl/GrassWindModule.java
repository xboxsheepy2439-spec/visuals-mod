package com.example.visualsmod.modules.impl;

import com.example.visualsmod.modules.Module;
import com.example.visualsmod.modules.ModuleCategory;

/**
 * Clean grass that moves with the wind (vertex animation via shader / model tweak).
 */
public class GrassWindModule extends Module {
    public GrassWindModule() {
        super("Grass Wind", "Makes grass look clean and sway with the wind.", ModuleCategory.WORLD);
        setSetting("strength", 1.0f);
        setSetting("speed", 2.0f);
        setSetting("enabled", false);
    }

    public float getStrength() { return ((Number) getSetting("strength", 1.0f)).floatValue(); }
    public float getSpeed() { return ((Number) getSetting("speed", 2.0f)).floatValue(); }

    @Override
    public void onRenderTick(float partialTicks) {}

    @Override
    public void onKeyPress() {}
}
