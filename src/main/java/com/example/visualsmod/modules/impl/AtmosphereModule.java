package com.example.visualsmod.modules.impl;

import com.example.visualsmod.modules.Module;
import com.example.visualsmod.modules.ModuleCategory;

/**
 * Atmosphere module: replaces the skybox with a planet.
 * Saturn, Uranus, Earth, Pluto, the Moon, Jupiter, etc.
 */
public class AtmosphereModule extends Module {
    public enum Planet { OFF, SATURN, URANUS, EARTH, PLUTO, MOON, JUPITER, MARS, NEPTUNE, VENUS }

    public AtmosphereModule() {
        super("Atmosphere", "Replaces the sky with a planet of your choice.", ModuleCategory.WORLD);
        setSetting("planet", 0); // index into Planet
        setSetting("size", 1.0f);
        setSetting("enabled", false);
    }

    public Planet getPlanet() {
        int i = ((Number) getSetting("planet", 0)).intValue();
        Planet[] values = Planet.values();
        if (i < 0 || i >= values.length) return Planet.OFF;
        return values[i];
    }

    public void setPlanet(Planet planet) {
        setSetting("planet", planet.ordinal());
    }

    public float getSize() { return ((Number) getSetting("size", 1.0f)).floatValue(); }

    @Override
    public void onRenderTick(float partialTicks) {}

    @Override
    public void onKeyPress() {}
}
