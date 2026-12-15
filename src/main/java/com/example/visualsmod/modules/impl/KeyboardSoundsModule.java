package com.example.visualsmod.modules.impl;

import com.example.visualsmod.modules.Module;
import com.example.visualsmod.modules.ModuleCategory;

/**
 * Keyboard sounds: clicky, clacky, smooth, quiet, etc.
 */
public class KeyboardSoundsModule extends Module {
    public KeyboardSoundsModule() {
        super("Keyboard Sounds", "Plays key sounds when typing (clicky, clacky, smooth, quiet).", ModuleCategory.SOUND);
        setSetting("type", 0); // 0=none,1=clicky,2=clacky,3=smooth,4=quiet
        setSetting("volume", 0.4f);
        setSetting("enabled", false);
    }

    public int getType() { return ((Number) getSetting("type", 0)).intValue(); }
    public float getVolume() { return ((Number) getSetting("volume", 0.4f)).floatValue(); }

    @Override
    public void onRenderTick(float partialTicks) {}

    @Override
    public void onKeyPress() {}
}
