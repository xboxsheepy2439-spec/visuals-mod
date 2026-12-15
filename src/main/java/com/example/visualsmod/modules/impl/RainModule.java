package com.example.visualsmod.modules.impl;

import com.example.visualsmod.modules.Module;
import com.example.visualsmod.modules.ModuleCategory;

/**
 * Customizable rain: ripples, reflections, puddles, and rain quality.
 */
public class RainModule extends Module {
    public RainModule() {
        super("Custom Rain", "Customizable rain with ripples, reflections, and puddles.", ModuleCategory.WORLD);
        setSetting("ripples", true);
        setSetting("reflections", true);
        setSetting("puddles", true);
        setSetting("quality", 2); // 0=low,1=medium,2=high,3=ultra
        setSetting("speed", 1.0f);
        setSetting("enabled", false);
    }

    public boolean ripples() { return (Boolean) getSetting("ripples", true); }
    public boolean reflections() { return (Boolean) getSetting("reflections", true); }
    public boolean puddles() { return (Boolean) getSetting("puddles", true); }
    public int getQuality() { return ((Number) getSetting("quality", 2)).intValue(); }
    public float getSpeed() { return ((Number) getSetting("speed", 1.0f)).floatValue(); }

    @Override
    public void onRenderTick(float partialTicks) {}

    @Override
    public void onKeyPress() {}
}
