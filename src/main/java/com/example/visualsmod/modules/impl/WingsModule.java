package com.example.visualsmod.modules.impl;

import com.example.visualsmod.modules.Module;
import com.example.visualsmod.modules.ModuleCategory;

/**
 * Cosmetic wings rendered on the player's back.
 * Rendered via MixinPlayerRenderer / MixinLivingEntityRenderer.
 */
public class WingsModule extends Module {
    public WingsModule() {
        super("Wings", "Equips cosmetic wings on your back.", ModuleCategory.PLAYER);
        setSetting("type", 0); // 0=angel, 1=demon, 2=dragon, 3=mechanical
        setSetting("scale", 1.0f);
        setSetting("flap_speed", 3.0f);
        setSetting("tint_r", 1.0f);
        setSetting("tint_g", 1.0f);
        setSetting("tint_b", 1.0f);
        setSetting("enabled", false);
    }

    public int getType() { return ((Number) getSetting("type", 0)).intValue(); }
    public float getScale() { return ((Number) getSetting("scale", 1.0f)).floatValue(); }
    public float getFlapSpeed() { return ((Number) getSetting("flap_speed", 3.0f)).floatValue(); }

    @Override
    public void onRenderTick(float partialTicks) {}

    @Override
    public void onKeyPress() {}
}
