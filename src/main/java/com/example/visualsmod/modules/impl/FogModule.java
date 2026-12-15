package com.example.visualsmod.modules.impl;

import com.example.visualsmod.modules.Module;
import com.example.visualsmod.modules.ModuleCategory;

/**
 * Disable/enable underwater and under-lava fog effects.
 */
public class FogModule extends Module {
    public FogModule() {
        super("No Water/Lava Fog", "Disables fog when under water or lava.", ModuleCategory.WORLD);
        setSetting("water", true);
        setSetting("lava", true);
        setSetting("enabled", false);
    }

    public boolean noWater() { return (Boolean) getSetting("water", true); }
    public boolean noLava() { return (Boolean) getSetting("lava", true); }

    @Override
    public void onRenderTick(float partialTicks) {}

    @Override
    public void onKeyPress() {}
}
