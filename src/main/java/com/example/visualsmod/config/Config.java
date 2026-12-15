package com.example.visualsmod.config;

import com.example.visualsmod.VisualsMod;
import com.example.visualsmod.modules.Module;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.*;
import java.nio.file.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Simple JSON-backed config. Every module is disabled by default.
 * Stores per-module enabled state + a generic key/value map for module settings.
 */
public class Config {
    public static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private final Path configDir;
    private final Path configFile;
    private JsonObject root = new JsonObject();

    public Config() {
        this.configDir = Paths.get(System.getProperty("user.dir"), "config");
        this.configFile = configDir.resolve("visualsmod.json");
        load();
    }

    public void load() {
        try {
            if (Files.exists(configFile)) {
                String json = Files.readString(configFile);
                root = JsonParser.parseString(json).getAsJsonObject();
            } else {
                Files.createDirectories(configDir);
            }
        } catch (IOException e) {
            VisualsMod.LOGGER.error("Failed to load Visuals Mod config", e);
        }
    }

    public void save() {
        try {
            Files.createDirectories(configDir);
            Files.writeString(configFile, GSON.toJson(root));
        } catch (IOException e) {
            VisualsMod.LOGGER.error("Failed to save Visuals Mod config", e);
        }
    }

    public void loadModuleState(Module module) {
        JsonObject modObj = root.getAsJsonObject(module.getName());
        boolean enabled = modObj != null && modObj.get("enabled").getAsBoolean();
        module.setEnabled(enabled);
        if (modObj != null && modObj.has("settings")) {
            module.setSettings(modObj.getAsJsonObject("settings"));
        }
    }

    public void saveModuleState(Module module) {
        JsonObject modObj = new JsonObject();
        modObj.addProperty("enabled", module.isEnabled());
        modObj.add("settings", module.getSettings());
        root.add(module.getName(), modObj);
        save();
    }

    public JsonObject getRoot() {
        return root;
    }

    // Generic setting getters (used by module stubs / GUI)
    public float getFloat(String module, String key, float def) {
        JsonObject m = root.getAsJsonObject(module);
        if (m != null && m.has("settings")) {
            JsonObject s = m.getAsJsonObject("settings");
            if (s.has(key)) return s.get(key).getAsFloat();
        }
        return def;
    }

    public int getInt(String module, String key, int def) {
        JsonObject m = root.getAsJsonObject(module);
        if (m != null && m.has("settings")) {
            JsonObject s = m.getAsJsonObject("settings");
            if (s.has(key)) return s.get(key).getAsInt();
        }
        return def;
    }

    public boolean getBoolean(String module, String key, boolean def) {
        JsonObject m = root.getAsJsonObject(module);
        if (m != null && m.has("settings")) {
            JsonObject s = m.getAsJsonObject("settings");
            if (s.has(key)) return s.get(key).getAsBoolean();
        }
        return def;
    }

    public String getString(String module, String key, String def) {
        JsonObject m = root.getAsJsonObject(module);
        if (m != null && m.has("settings")) {
            JsonObject s = m.getAsJsonObject("settings");
            if (s.has(key)) return s.get(key).getAsString();
        }
        return def;
    }

    public void set(String module, String key, Object value) {
        root.computeIfAbsent(module, k -> new JsonObject());
        JsonObject m = root.getAsJsonObject(module);
        JsonObject s = m.computeIfAbsent("settings", k -> new JsonObject());
        if (value instanceof Number n) {
            if (n instanceof Float || n instanceof Double) s.addProperty(key, n.doubleValue());
            else s.addProperty(key, n.intValue());
        } else if (value instanceof Boolean b) {
            s.addProperty(key, b);
        } else {
            s.addProperty(key, String.valueOf(value));
        }
        save();
    }
}
