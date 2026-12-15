package com.example.visualsmod.modules.impl;

import com.example.visualsmod.modules.Module;
import com.example.visualsmod.modules.ModuleCategory;

/**
 * Jump tiles: smooth, satisfying particles under your feet when you jump.
 */
public class JumpTilesModule extends Module {
    public JumpTilesModule() {
        super("Jump Tiles", "Spawns smooth tiles under your feet when jumping.", ModuleCategory.RENDER);
        setSetting("color_r", 0.2f);
        setSetting("color_g", 0.6f);
        setSetting("color_b", 1.0f);
        setSetting("lifetime", 10);
        setSetting("count", 8);
        setSetting("enabled", false);
    }

    public float getR() { return ((Number) getSetting("color_r", 0.2f)).floatValue(); }
    public float getG() { return ((Number) getSetting("color_g", 0.6f)).floatValue(); }
    public float getB() { return ((Number) getSetting("color_b", 1.0f)).floatValue(); }
    public int getLifetime() { return ((Number) getSetting("lifetime", 10)).intValue(); }
    public int getCount() { return ((Number) getSetting("count", 8)).intValue(); }

    @Override
    public void onRenderTick(float partialTicks) {}

    @Override
    public void onKeyPress() {}
}
