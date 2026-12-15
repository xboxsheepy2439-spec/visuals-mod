package com.example.visualsmod.modules.impl;

import com.example.visualsmod.modules.Module;
import com.example.visualsmod.modules.ModuleCategory;

/**
 * Kill effects. Includes:
 *  - Red blade shining down from the sky and stabbing the killed target.
 *  - White glowing blade with a yellow presence around it.
 */
public class KillEffectsModule extends Module {
    public KillEffectsModule() {
        super("Kill Effects", "Spawns cinematic blade effects when you kill an entity.", ModuleCategory.RENDER);
        setSetting("type", 0); // 0=none, 1=red blade, 2=white glowing blade + yellow presence
        setSetting("duration", 20); // ticks
        setSetting("enabled", false);
    }

    public int getType() { return ((Number) getSetting("type", 0)).intValue(); }
    public int getDuration() { return ((Number) getSetting("duration", 20)).intValue(); }

    @Override
    public void onRenderTick(float partialTicks) {}

    @Override
    public void onKeyPress() {}
}
