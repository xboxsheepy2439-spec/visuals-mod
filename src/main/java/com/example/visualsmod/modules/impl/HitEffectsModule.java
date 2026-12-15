package com.example.visualsmod.modules.impl;

import com.example.visualsmod.modules.Module;
import com.example.visualsmod.modules.ModuleCategory;

/**
 * Hit effects: a bouncy rippling wave + a final hit effect.
 * Adjustable colors: yellow, white, red, blue, etc.
 */
public class HitEffectsModule extends Module {
    public HitEffectsModule() {
        super("Hit Effects", "Smooth bouncy ripple wave + final hit on entity hits.", ModuleCategory.RENDER);
        setSetting("color_r", 1.0f);
        setSetting("color_g", 1.0f);
        setSetting("color_b", 1.0f);
        setSetting("wave_count", 3);
        setSetting("final_effect", 0); // 0=flash, 1=star, 2=shatter
        setSetting("enabled", false);
    }

    public float getR() { return ((Number) getSetting("color_r", 1.0f)).floatValue(); }
    public float getG() { return ((Number) getSetting("color_g", 1.0f)).floatValue(); }
    public float getB() { return ((Number) getSetting("color_b", 1.0f)).floatValue(); }
    public int getWaveCount() { return ((Number) getSetting("wave_count", 3)).intValue(); }
    public int getFinalEffect() { return ((Number) getSetting("final_effect", 0)).intValue(); }

    @Override
    public void onRenderTick(float partialTicks) {}

    @Override
    public void onKeyPress() {}
}
