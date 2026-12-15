package com.example.visualsmod.modules;

public enum ModuleCategory {
    RENDER("Render"),
    PLAYER("Player"),
    WORLD("World"),
    GUI("GUI"),
    SOUND("Sound");

    public final String label;
    ModuleCategory(String label) { this.label = label; }
}
