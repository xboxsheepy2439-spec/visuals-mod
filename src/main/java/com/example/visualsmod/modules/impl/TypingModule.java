package com.example.visualsmod.modules.impl;

import com.example.visualsmod.modules.Module;
import com.example.visualsmod.modules.ModuleCategory;

/**
 * Animated typing instead of Minecraft's casual typewriter typing.
 */
public class TypingModule extends Module {
    public TypingModule() {
        super("Animated Typing", "Replaces typewriter typing with smooth animated typing.", ModuleCategory.GUI);
        setSetting("speed", 1.0f);
        setSetting("enabled", false);
    }

    public float getSpeed() { return ((Number) getSetting("speed", 1.0f)).floatValue(); }

    @Override
    public void onRenderTick(float partialTicks) {}

    @Override
    public void onKeyPress() {}
}
