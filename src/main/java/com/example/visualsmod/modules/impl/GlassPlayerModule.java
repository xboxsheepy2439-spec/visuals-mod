package com.example.visualsmod.modules.impl;

import com.example.visualsmod.modules.Module;
import com.example.visualsmod.modules.ModuleCategory;

/**
 * Makes the player look like glass with satisfying edges.
 * Applied via entity renderer mixins (translucent pass + edge outline).
 */
public class GlassPlayerModule extends Module {
    public GlassPlayerModule() {
        super("Glass Player", "Makes the player look like glass with clean edges.", ModuleCategory.PLAYER);
        setSetting("transparency", 0.55f);
        setSetting("edge_thickness", 1.2f);
        setSetting("edge_tint_r", 0.6f);
        setSetting("edge_tint_g", 0.9f);
        setSetting("edge_tint_b", 1.0f);
        setSetting("enabled", false);
    }

    public float getTransparency() { return ((Number) getSetting("transparency", 0.55f)).floatValue(); }
    public float getEdgeThickness() { return ((Number) getSetting("edge_thickness", 1.2f)).floatValue(); }
    public float getEdgeR() { return ((Number) getSetting("edge_tint_r", 0.6f)).floatValue(); }
    public float getEdgeG() { return ((Number) getSetting("edge_tint_g", 0.9f)).floatValue(); }
    public float getEdgeB() { return ((Number) getSetting("edge_tint_b", 1.0f)).floatValue(); }

    @Override
    public void onRenderTick(float partialTicks) {}

    @Override
    public void onKeyPress() {}
}
