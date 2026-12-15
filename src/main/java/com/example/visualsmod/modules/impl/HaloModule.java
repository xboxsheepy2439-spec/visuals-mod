package com.example.visualsmod.modules.impl;

import com.example.visualsmod.modules.Module;
import com.example.visualsmod.modules.ModuleCategory;

/**
 * Cool 3D halo rendered above the player's head.
 * Rendered in MixinLivingEntityRenderer / MixinPlayerRenderer.
 */
public class HaloModule extends Module {
    public HaloModule() {
        super("Halo", "Renders a cool 3D halo above your head.", ModuleCategory.PLAYER);
        setSetting("size", 0.6f);
        setSetting("tint_r", 1.0f);
        setSetting("tint_g", 0.8f);
        setSetting("tint_b", 0.2f);
        setSetting("speed", 2.0f);
        setSetting("enabled", false);
    }

    public float getSize() { return ((Number) getSetting("size", 0.6f)).floatValue(); }
    public float getR() { return ((Number) getSetting("tint_r", 1.0f)).floatValue(); }
    public float getG() { return ((Number) getSetting("tint_g", 0.8f)).floatValue(); }
    public float getB() { return ((Number) getSetting("tint_b", 0.2f)).floatValue(); }
    public float getSpeed() { return ((Number) getSetting("speed", 2.0f)).floatValue(); }

    @Override
    public void onRenderTick(float partialTicks) {}

    @Override
    public void onKeyPress() {}
}
