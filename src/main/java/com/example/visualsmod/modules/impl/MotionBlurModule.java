package com.example.visualsmod.modules.impl;

import com.example.visualsmod.modules.Module;
import com.example.visualsmod.modules.ModuleCategory;

/**
 * Post-process motion blur (1-5x strength).
 * The actual blur is applied in MixinGameRenderer via a shader program.
 */
public class MotionBlurModule extends Module {
    public MotionBlurModule() {
        super("Motion Blur", "Adds an adjustable post-process motion blur to the game.", ModuleCategory.RENDER);
        setSetting("strength", 2.0f);   // 1-5x
        setSetting("enabled", false);
    }

    public float getStrength() {
        return ((Number) getSetting("strength", 2.0f)).floatValue();
    }

    public void setStrength(float strength) {
        strength = Math.clamp(strength, 1.0f, 5.0f);
        setSetting("strength", strength);
    }

    @Override
    public void onRenderTick(float partialTicks) {
        // No per-tick logic needed; blur is applied at render time by the mixin.
    }

    @Override
    public void onKeyPress() {}
}
