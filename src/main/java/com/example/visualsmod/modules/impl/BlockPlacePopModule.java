package com.example.visualsmod.modules.impl;

import com.example.visualsmod.modules.Module;
import com.example.visualsmod.modules.ModuleCategory;

/**
 * Block placing: satisfying pop-in effect when you place a block.
 */
public class BlockPlacePopModule extends Module {
    public BlockPlacePopModule() {
        super("Block Place Pop", "Adds a satisfying pop-in effect when placing blocks.", ModuleCategory.RENDER);
        setSetting("scale_start", 0.2f);
        setSetting("scale_end", 1.0f);
        setSetting("duration", 6);
        setSetting("enabled", false);
    }

    public float getStart() { return ((Number) getSetting("scale_start", 0.2f)).floatValue(); }
    public float getEnd() { return ((Number) getSetting("scale_end", 1.0f)).floatValue(); }
    public int getDuration() { return ((Number) getSetting("duration", 6)).intValue(); }

    @Override
    public void onRenderTick(float partialTicks) {}

    @Override
    public void onKeyPress() {}
}
