package com.example.visualsmod.modules;

import com.example.visualsmod.VisualsMod;
import com.google.gson.JsonObject;

/**
 * Base class for every visual module. All modules are disabled (closed) by default.
 * Each module can expose settings stored in Config as JSON key/value pairs.
 */
public abstract class Module {
    private final String name;
    private final String description;
    private final ModuleCategory category;
    private boolean enabled = false; // CLOSED BY DEFAULT
    protected JsonObject settings = new JsonObject();

    public Module(String name, String description, ModuleCategory category) {
        this.name = name;
        this.description = description;
        this.category = category;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public ModuleCategory getCategory() { return category; }
    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
    public void toggle() { this.enabled = !enabled; }

    public JsonObject getSettings() { return settings; }
    public void setSettings(JsonObject settings) { this.settings = settings; }

    public <T> T getSetting(String key, T defaultValue) {
        if (settings.has(key)) {
            var el = settings.get(key);
            if (defaultValue instanceof Float) return (T) Float.valueOf(el.getAsFloat());
            if (defaultValue instanceof Integer) return (T) Integer.valueOf(el.getAsInt());
            if (defaultValue instanceof Boolean) return (T) Boolean.valueOf(el.getAsBoolean());
            return (T) el.getAsString();
        }
        return defaultValue;
    }

    public void setSetting(String key, Object value) {
        if (value instanceof Number n) {
            if (value instanceof Float || value instanceof Double) settings.addProperty(key, n.doubleValue());
            else settings.addProperty(key, n.intValue());
        } else if (value instanceof Boolean b) {
            settings.addProperty(key, b);
        } else {
            settings.addProperty(key, String.valueOf(value));
        }
        VisualsMod.CONFIG.saveModuleState(this);
    }

    /** Called every render tick while enabled. */
    public abstract void onRenderTick(float partialTicks);

    /** Called when the module's keybind / toggle is pressed. */
    public abstract void onKeyPress();

    /** Called when the module is enabled. */
    public void onEnable() {}

    /** Called when the module is disabled. */
    public void onDisable() {}
}
