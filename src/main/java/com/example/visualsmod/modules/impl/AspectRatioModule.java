package com.example.visualsmod.modules.impl;

import com.example.visualsmod.modules.Module;
import com.example.visualsmod.modules.ModuleCategory;

/**
 * Aspect ratio: changes the aspect ratio of JUST the game client (window/render area).
 */
public class AspectRatioModule extends Module {
    public AspectRatioModule() {
        super("Aspect Ratio", "Changes the aspect ratio of the game client only.", ModuleCategory.RENDER);
        setSetting("width", 16);
        setSetting("height", 9);
        setSetting("enabled", false);
    }

    public int getWidth() { return ((Number) getSetting("width", 16)).intValue(); }
    public int getHeight() { return ((Number) getSetting("height", 9)).intValue(); }

    @Override
    public void onRenderTick(float partialTicks) {}

    @Override
    public void onKeyPress() {}
}
