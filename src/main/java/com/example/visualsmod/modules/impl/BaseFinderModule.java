package com.example.visualsmod.modules.impl;

import com.example.visualsmod.modules.Module;
import com.example.visualsmod.modules.ModuleCategory;

/**
 * Find bases through walls by detecting chests, spawners, and other player-made items.
 */
public class BaseFinderModule extends Module {
    public BaseFinderModule() {
        super("Base Finder", "Highlights chests, spawners, and player-made containers through walls.", ModuleCategory.RENDER);
        setSetting("color_r", 1.0f);
        setSetting("color_g", 0.0f);
        setSetting("color_b", 0.0f);
        setSetting("range", 96.0);
        setSetting("enabled", false);
    }

    public float getR() { return ((Number) getSetting("color_r", 1.0f)).floatValue(); }
    public float getG() { return ((Number) getSetting("color_g", 0.0f)).floatValue(); }
    public float getB() { return ((Number) getSetting("color_b", 0.0f)).floatValue(); }
    public double getRange() { return ((Number) getSetting("range", 96.0)).doubleValue(); }

    @Override
    public void onRenderTick(float partialTicks) {}

    @Override
    public void onKeyPress() {}
}
