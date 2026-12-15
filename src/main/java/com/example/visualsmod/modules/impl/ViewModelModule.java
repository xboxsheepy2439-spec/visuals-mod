package com.example.visualsmod.modules.impl;

import com.example.visualsmod.modules.Module;
import com.example.visualsmod.modules.ModuleCategory;

/**
 * View model: adjust the x, y, z placement of the first-person hand/item.
 */
public class ViewModelModule extends Module {
    public ViewModelModule() {
        super("View Model", "Adjust first-person hand/item X, Y, Z placement.", ModuleCategory.RENDER);
        setSetting("offset_x", 0.0);
        setSetting("offset_y", 0.0);
        setSetting("offset_z", 0.0);
        setSetting("enabled", false);
    }

    public double getX() { return ((Number) getSetting("offset_x", 0.0)).doubleValue(); }
    public double getY() { return ((Number) getSetting("offset_y", 0.0)).doubleValue(); }
    public double getZ() { return ((Number) getSetting("offset_z", 0.0)).doubleValue(); }

    @Override
    public void onRenderTick(float partialTicks) {}

    @Override
    public void onKeyPress() {}
}
