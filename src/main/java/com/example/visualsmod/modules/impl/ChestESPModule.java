package com.example.visualsmod.modules.impl;

import com.example.visualsmod.modules.Module;
import com.example.visualsmod.modules.ModuleCategory;

/**
 * Highlights chests through walls (ESP).
 */
public class ChestESPModule extends Module {
    public ChestESPModule() {
        super("Chest ESP", "Highlights chests through walls.", ModuleCategory.RENDER);
        setSetting("color_r", 1.0f);
        setSetting("color_g", 0.6f);
        setSetting("color_b", 0.0f);
        setSetting("range", 64.0);
        setSetting("enabled", false);
    }

    public float getR() { return ((Number) getSetting("color_r", 1.0f)).floatValue(); }
    public float getG() { return ((Number) getSetting("color_g", 0.6f)).floatValue(); }
    public float getB() { return ((Number) getSetting("color_b", 0.0f)).floatValue(); }
    public double getRange() { return ((Number) getSetting("range", 64.0)).doubleValue(); }

    @Override
    public void onRenderTick(float partialTicks) {}

    @Override
    public void onKeyPress() {}
}
