package com.example.visualsmod.modules.impl;

import com.example.visualsmod.modules.Module;
import com.example.visualsmod.modules.ModuleCategory;

/**
 * Change the glow / enchantment tint of anything enchanted.
 */
public class EnchantTintModule extends Module {
    public EnchantTintModule() {
        super("Enchant Tint", "Changes the glow/enchantment tint of enchanted items.", ModuleCategory.RENDER);
        setSetting("color_r", 1.0f);
        setSetting("color_g", 1.0f);
        setSetting("color_b", 1.0f);
        setSetting("intensity", 1.0f);
        setSetting("enabled", false);
    }

    public float getR() { return ((Number) getSetting("color_r", 1.0f)).floatValue(); }
    public float getG() { return ((Number) getSetting("color_g", 1.0f)).floatValue(); }
    public float getB() { return ((Number) getSetting("color_b", 1.0f)).floatValue(); }
    public float getIntensity() { return ((Number) getSetting("intensity", 1.0f)).floatValue(); }

    @Override
    public void onRenderTick(float partialTicks) {}

    @Override
    public void onKeyPress() {}
}
