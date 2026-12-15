package com.example.visualsmod;

import com.example.visualsmod.config.Config;
import com.example.visualsmod.modules.Module;
import com.example.visualsmod.modules.ModuleCategory;
import com.example.visualsmod.modules.impl.*;
import com.example.visualsmod.client.gui.MainGuiScreen;
import com.example.visualsmod.client.gui.MenuGuiScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

/**
 * Visuals Mod - Main entry point.
 * Registers keybinds, config, all modules, and the R-Shift GUI toggles.
 */
public class VisualsMod implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static final String MOD_ID = "visualsmod";
    public static final String MOD_NAME = "Visuals Mod";

    // ------------------------------------------------------------------ Keybinds
    public static KeyBinding GUI_TOGGLE_BIND;
    public static KeyBinding MENU_TOGGLE_BIND; // Right-Shift in main menu -> separate menu

    // ------------------------------------------------------------------ Config / Modules
    public static Config CONFIG;
    public static final List<Module> MODULES = new ArrayList<>();

    // Individual module instances (easy access from mixins/GUI)
    public static WingsModule WINGS;
    public static HaloModule HALO;
    public static MotionBlurModule MOTION_BLUR;
    public static AtmosphereModule ATMOSPHERE;
    public static JumpTilesModule JUMP_TILES;
    public static ChinaHatModule CHINA_HAT;
    public static GlassPlayerModule GLASS_PLAYER;
    public static RainModule RAIN;
    public static GrassWindModule GRASS_WIND;
    public static WindAmbienceModule WIND_AMBIENCE;
    public static BlockHighlightModule BLOCK_HIGHLIGHT;
    public static BlockPlacePopModule BLOCK_PLACE_POP;
    public static EnchantTintModule ENCHANT_TINT;
    public static KillEffectsModule KILL_EFFECTS;
    public static HandSkinModule HAND_SKIN;
    public static BlockTilesModule BLOCK_TILES;
    public static ViewModelModule VIEW_MODEL;
    public static HitEffectsModule HIT_EFFECTS;
    public static TypingModule TYPING;
    public static KeyboardSoundsModule KEYBOARD_SOUNDS;
    public static AspectRatioModule ASPECT_RATIO;
    public static ChestESPModule CHEST_ESP;
    public static FogModule FOG;
    public static BaseFinderModule BASE_FINDER;

    @Override
    public void onInitializeClient() {
        CONFIG = new Config();

        // --- Keybinds ---
        // R-Shift = 340 in GLFW (GLFW_KEY_RIGHT_SHIFT)
        GUI_TOGGLE_BIND = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.visualsmod.toggle_gui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.visualsmod"
        ));
        MENU_TOGGLE_BIND = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.visualsmod.toggle_menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.visualsmod"
        ));

        // --- Register all modules (closed/disabled by default) ---
        registerModule(WINGS = new WingsModule());
        registerModule(HALO = new HaloModule());
        registerModule(MOTION_BLUR = new MotionBlurModule());
        registerModule(ATMOSPHERE = new AtmosphereModule());
        registerModule(JUMP_TILES = new JumpTilesModule());
        registerModule(CHINA_HAT = new ChinaHatModule());
        registerModule(GLASS_PLAYER = new GlassPlayerModule());
        registerModule(RAIN = new RainModule());
        registerModule(GRASS_WIND = new GrassWindModule());
        registerModule(WIND_AMBIENCE = new WindAmbienceModule());
        registerModule(BLOCK_HIGHLIGHT = new BlockHighlightModule());
        registerModule(BLOCK_PLACE_POP = new BlockPlacePopModule());
        registerModule(ENCHANT_TINT = new EnchantTintModule());
        registerModule(KILL_EFFECTS = new KillEffectsModule());
        registerModule(HAND_SKIN = new HandSkinModule());
        registerModule(BLOCK_TILES = new BlockTilesModule());
        registerModule(VIEW_MODEL = new ViewModelModule());
        registerModule(HIT_EFFECTS = new HitEffectsModule());
        registerModule(TYPING = new TypingModule());
        registerModule(KEYBOARD_SOUNDS = new KeyboardSoundsModule());
        registerModule(ASPECT_RATIO = new AspectRatioModule());
        registerModule(CHEST_ESP = new ChestESPModule());
        registerModule(FOG = new FogModule());
        registerModule(BASE_FINDER = new BaseFinderModule());

        // --- Keybind input handling (client tick) ---
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (GUI_TOGGLE_BIND.wasPressed()) {
                toggleMainGui(client);
            }
            while (MENU_TOGGLE_BIND.wasPressed()) {
                toggleMenuGui(client);
            }
        });
    }

    private void registerModule(Module module) {
        MODULES.add(module);
        CONFIG.loadModuleState(module); // disabled by default unless saved otherwise
    }

    private void toggleMainGui(net.minecraft.client.MinecraftClient client) {
        // Only open in-game, not on top of another screen
        if (client.player == null) return;
        if (client.currentScreen == null) {
            client.setScreen(new MainGuiScreen());
        } else {
            client.setScreen(null);
        }
    }

    private void toggleMenuGui(net.minecraft.client.MinecraftClient client) {
        // Main-menu-only separate GUI
        if (client.player != null) return; // in-game -> ignore
        if (client.currentScreen == null || client.currentScreen instanceof net.minecraft.client.gui.screen.MainMenuScreen) {
            client.setScreen(new MenuGuiScreen(client.currentScreen));
        } else {
            client.setScreen(null);
        }
    }

    public static Module getModuleByName(String name) {
        return MODULES.stream().filter(m -> m.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }
}
