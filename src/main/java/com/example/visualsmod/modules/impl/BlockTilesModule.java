package com.example.visualsmod.modules.impl;

import com.example.visualsmod.modules.Module;
import com.example.visualsmod.modules.ModuleCategory;

/**
 * Block tiles when you walk: highlights the block you were / are standing on.
 */
public class BlockTilesModule extends Module {
    public BlockTilesModule() {
        super("Block Tiles", "Highlights the block you are standing on as you walk.", ModuleCategory.RENDER);
        setSetting("color_r", 0.0f);
        setSetting("color_g", 0.8f);
        setSetting("color_b", 1.0f);
        setSetting("lifetime", 15);
        setSetting("enabled", false);
    }

    public float getR() { return ((Number) getSetting("color_r", 0.0f)).floatValue(); }
    public float getG() { return ((Number) getSetting("color_g", 0.8f)).floatValue(); }
    public float getB() { return ((Number) getSetting("color_b", 1.0f)).floatValue(); }
    public int getLifetime() { return ((Number) getSetting("lifetime", 15)).intValue(); }

    @Override
    public void onRenderTick(float partialTicks) {}

    @Override
    public void onKeyPress() {}
}
