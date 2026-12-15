package com.example.visualsmod.modules.impl;

import com.example.visualsmod.modules.Module;
import com.example.visualsmod.modules.ModuleCategory;

/**
 * First-person hand look: galaxy, gold, diamond, etc.
 */
public class HandSkinModule extends Module {
    public enum Skin { DEFAULT, GALAXY, GOLD, DIAMOND, EMERALD, NETHERITE, OBSIDIAN }

    public HandSkinModule() {
        super("Hand Skin", "Changes what your hand looks like in first person.", ModuleCategory.PLAYER);
        setSetting("skin", 0); // index into Skin
        setSetting("glow", 0.3f);
        setSetting("enabled", false);
    }

    public Skin getSkin() {
        Skin[] values = Skin.values();
        int i = ((Number) getSetting("skin", 0)).intValue();
        if (i < 0 || i >= values.length) return Skin.DEFAULT;
        return values[i];
    }

    public float getGlow() { return ((Number) getSetting("glow", 0.3f)).floatValue(); }

    @Override
    public void onRenderTick(float partialTicks) {}

    @Override
    public void onKeyPress() {}
}
