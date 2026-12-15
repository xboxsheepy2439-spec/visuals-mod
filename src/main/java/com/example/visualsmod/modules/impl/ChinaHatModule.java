package com.example.visualsmod.modules.impl;

import com.example.visualsmod.modules.Module;
import com.example.visualsmod.modules.ModuleCategory;

/**
 * China hat: really customizable cosmetic hat worn by the player.
 */
public class ChinaHatModule extends Module {
    public ChinaHatModule() {
        super("China Hat", "A fully customizable china hat worn on your head.", ModuleCategory.PLAYER);
        setSetting("size", 1.0f);
        setSetting("offset_y", 0.0f);
        setSetting("tint_r", 1.0f);
        setSetting("tint_g", 1.0f);
        setSetting("tint_b", 1.0f);
        setSetting("pattern", 0); // 0=none, 1=stripes, 2=dots, 3=emblem
        setSetting("enabled", false);
    }

    public float getSize() { return ((Number) getSetting("size", 1.0f)).floatValue(); }
    public float getOffsetY() { return ((Number) getSetting("offset_y", 0.0f)).floatValue(); }
    public float getR() { return ((Number) getSetting("tint_r", 1.0f)).floatValue(); }
    public float getG() { return ((Number) getSetting("tint_g", 1.0f)).floatValue(); }
    public float getB() { return ((Number) getSetting("tint_b", 1.0f)).floatValue(); }
    public int getPattern() { return ((Number) getSetting("pattern", 0)).intValue(); }

    @Override
    public void onRenderTick(float partialTicks) {}

    @Override
    public void onKeyPress() {}
}
