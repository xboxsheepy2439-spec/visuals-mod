package com.example.visualsmod.modules.impl;

import com.example.visualsmod.modules.Module;
import com.example.visualsmod.modules.ModuleCategory;

/**
 * Block highlighting: highlights the block you're looking at.
 */
public class BlockHighlightModule extends Module {
    public BlockHighlightModule() {
        super("Block Highlight", "Highlights the block you are looking at.", ModuleCategory.RENDER);
        setSetting("color_r", 0.0f);
        setSetting("color_g", 1.0f);
        setSetting("color_b", 0.0f);
        setSetting("thickness", 2.0f);
        setSetting("enabled", false);
    }

    public float getR() { return ((Number) getSetting("color_r", 0.0f)).floatValue(); }
    public float getG() { return ((Number) getSetting("color_g", 1.0f)).floatValue(); }
    public float getB() { return ((Number) getSetting("color_b", 0.0f)).floatValue(); }
    public float getThickness() { return ((Number) getSetting("thickness", 2.0f)).floatValue(); }

    @Override
    public void onRenderTick(float partialTicks) {}

    @Override
    public void onKeyPress() {}
}
