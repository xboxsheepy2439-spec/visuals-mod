package com.example.visualsmod.client.gui;

import com.example.visualsmod.VisualsMod;
import com.example.visualsmod.modules.Module;
import com.example.visualsmod.modules.ModuleCategory;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.util.Window;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * The main in-game GUI (opened/closed with R-Shift, closed by default).
 * Glass look: rounded semi-transparent panels, clean clicking effects,
 * and a GUI motion-blur approximation when the Motion Blur module is on.
 */
public class MainGuiScreen extends Screen {
    private static final int PANEL_X = 60;
    private static final int PANEL_Y = 40;
    private static final int PANEL_W = 560;
    private static final int PANEL_H = 320;

    private ModuleCategory selectedCategory = ModuleCategory.RENDER;
    private Module selectedModule = null;
    private int scroll = 0;

    private final List<ButtonWidget> categoryButtons = new ArrayList<>();
    private final List<ModuleButton> moduleButtons = new ArrayList<>();

    public MainGuiScreen() {
        super(Text.literal("Visuals Mod"));
    }

    @Override
    protected void init() {
        super.init();
        categoryButtons.clear();
        moduleButtons.clear();

        int catX = PANEL_X + 20;
        int catY = PANEL_Y + 20;
        int gap = 42;
        int i = 0;
        for (ModuleCategory cat : ModuleCategory.values()) {
            ButtonWidget b = ButtonWidget.builder(Text.literal(cat.label), btn -> {
                selectedCategory = cat;
                selectedModule = null;
                rebuildModules();
            }).dimensions(catX, catY + i * gap, 120, 30).build();
            categoryButtons.add(b);
            addDrawableChild(b);
            i++;
        }

        rebuildModules();
    }

    private void rebuildModules() {
        // remove old module buttons
        for (ModuleButton mb : moduleButtons) {
            MainGuiScreen.this.children.remove(mb);
        }
        moduleButtons.clear();

        List<Module> mods = VisualsMod.MODULES.stream()
                .filter(m -> m.getCategory() == selectedCategory)
                .collect(Collectors.toList());

        int x = PANEL_X + 160;
        int y = PANEL_Y + 20;
        int rowH = 34;
        for (int j = 0; j < mods.size(); j++) {
            Module m = mods.get(j);
            ModuleButton mb = new ModuleButton(x, y + j * rowH - scroll, 360, 30, m);
            moduleButtons.add(mb);
            addDrawableChild(mb);
        }

        // settings panel (right) built lazily in render via renderSettings
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
        int max = Math.max(0, (VisualsMod.MODULES.size()) * 34 - (PANEL_H - 60));
        scroll = (int) Math.clamp(scroll - (int) (amount * 20), 0, max);
        rebuildModules();
        return true;
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
            this.client.setScreen(null);
            return true;
        }
        if (keyCode == GLFW.GLFW_KEY_RIGHT_SHIFT) {
            this.client.setScreen(null);
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public void render(int mouseX, int mouseY, float delta) {
        // Draw blurred/dimmed background of the world behind the GUI
        this.fillGradient(0, 0, this.width, this.height, 0x44000000, 0x66000000);

        // ---- GUI motion blur approximation (glass streak) ----
        if (VisualsMod.MOTION_BLUR != null && VisualsMod.MOTION_BLUR.isEnabled()) {
            float strength = VisualsMod.MOTION_BLUR.getStrength();
            int passes = (int) Math.clamp(strength, 1, 5);
            for (int p = 0; p < passes; p++) {
                float off = (p + 1) * 1.5f * strength;
                this.fillGradient(0, (int) off, this.width, (int) off + 2, 0x1aFFFFFF, 0x00FFFFFF);
                this.fillGradient(0, this.height - (int) off - 2, this.width, this.height - (int) off, 0x00FFFFFF, 0x1aFFFFFF);
            }
        }

        drawCenteredTextWithShadow(this.textRenderer, Text.literal("Visuals Mod"), this.width / 2, PANEL_Y - 24, 0xFFFFFF);

        drawGlassPanel(PANEL_X, PANEL_Y, PANEL_W, PANEL_H);

        // category column
        for (ButtonWidget b : categoryButtons) {
            b.setSelected(b.getMessage().getString().equals(selectedCategory.label));
            b.render(mouseX, mouseY, delta);
        }

        // module list clip area
        int clipX = PANEL_X + 160;
        int clipY = PANEL_Y + 10;
        int clipW = 370;
        int clipH = PANEL_H - 20;
        this.fill(clipX, clipY, clipX + clipW, clipY + clipH, 0x22000000);

        // render module buttons manually respecting scroll + clip
        for (ModuleButton mb : moduleButtons) {
            mb.render(mouseX, mouseY, delta, clipX, clipY, clipW, clipH);
        }

        // settings panel for selected module
        if (selectedModule != null) {
            int sx = PANEL_X + PANEL_W - 180;
            int sy = PANEL_Y + 20;
            int sw = 160;
            int sh = PANEL_H - 40;
            drawGlassPanel(sx, sy, sw, sh);
            drawCenteredTextWithShadow(this.textRenderer, selectedModule.getName(), sx + sw / 2, sy + 10, 0xFFFFFF);
            int ly = sy + 36;
            renderSettingSlider("Strength / Size", selectedModule.getSetting("strength", 1.0f) instanceof Number ? ((Number) selectedModule.getSetting("strength", 1.0f)).floatValue() : 1.0f, sx + 10, ly, sw - 20, 0, 5, v -> selectedModule.setSetting("strength", v));
            ly += 40;
            renderSettingSlider("Transparency", selectedModule.getSetting("transparency", 0.5f) instanceof Number ? ((Number) selectedModule.getSetting("transparency", 0.5f)).floatValue() : 0.5f, sx + 10, ly, sw - 20, 0, 1, v -> selectedModule.setSetting("transparency", v));
            ly += 40;
            renderSettingSlider("Speed", selectedModule.getSetting("speed", 2.0f) instanceof Number ? ((Number) selectedModule.getSetting("speed", 2.0f)).doubleValue() : 2.0, sx + 10, ly, sw - 20, 0, 10, v -> selectedModule.setSetting("speed", v));
        }

        // footer hint
        drawCenteredTextWithShadow(this.textRenderer,
                Text.literal("R-Shift to close  •  ESC to close  •  Click a module to toggle"),
                this.width / 2, this.height - 24, 0xAAAAAA);
    }

    private void drawGlassPanel(int x, int y, int w, int h) {
        int radius = 10;
        // outer glow
        fillGradient(x - 2, y - 2, x + w + 2, y + h + 2, 0x30FFFFFF, 0x00FFFFFF);
        // main glass body
        fillGradient(x, y, x + w, y + h, 0x7A1A1A1A, 0x5A1A1A1A);
        // border
        fill(x, y, x + w, y + 1, 0x80FFFFFF);
        fill(x, y + h - 1, x + w, y + h, 0x40FFFFFF);
        fill(x, y, x + 1, y + h, 0x60FFFFFF);
        fill(x + w - 1, y, x + w, y + h, 0x40FFFFFF);
    }

    private void renderSettingSlider(String label, float value, int x, int y, int w, float min, float max,
                                     java.util.function.FloatConsumer onChange) {
        drawTextWithShadow(Text.literal(label), x, y, 0xDDDDDD);
        int barY = y + 12;
        fill(x, barY, x + w, barY + 6, 0x44FFFFFF);
        float t = (value - min) / (max - min);
        fill(x, barY, (int) (x + w * t), barY + 6, 0xFF00D4FF);
        fill((int) (x + w * t) - 2, barY - 2, (int) (x + w * t) + 2, barY + 8, 0xFFFFFFFF);
        drawTextWithShadow(Text.literal(String.format("%.2f", value)), x + w - 40, y, 0xAAAAAA);
    }

    private void drawTextWithShadow(Text text, int x, int y, int color) {
        this.textRenderer.draw(text, x, y, color);
        this.textRenderer.drawWithShadow(text, x, y, color);
    }

    /** Button that toggles a module with a clean clicking press effect. */
    private class ModuleButton extends ButtonWidget {
        private final Module module;
        private boolean pressed;

        ModuleButton(int x, int y, int w, int h, Module module) {
            super(x, y, w, h, Text.literal(module.getName() + "  [" + (module.isEnabled() ? "ON" : "OFF") + "]"), btn -> {
                module.toggle();
                pressed = true;
                VisualsMod.CONFIG.saveModuleState(module);
                this.setMessage(Text.literal(module.getName() + "  [" + (module.isEnabled() ? "ON" : "OFF") + "]"));
                if (module.isEnabled()) module.onEnable(); else module.onDisable();
            });
            this.module = module;
        }

        @Override
        public void render(int mouseX, int mouseY, float delta, int clipX, int clipY, int clipW, int clipH) {
            if (this.y < clipY || this.y + this.height > clipY + clipH) return; // simple clip
            boolean hovered = this.isHovered();
            int base = module.isEnabled() ? 0xFF00D4FF : 0x1FFFFFFF;
            int col = hovered ? 0xFF33E0FF : base;
            if (pressed) col = 0xFF77F0FF; // clean click flash
            pressed = false;

            // glass pill
            fill(this.x, this.y, this.x + this.width, this.y + this.height, col | 0x1A000000);
            fill(this.x, this.y, this.x + this.width, this.y + 1, col | 0x40000000);
            MainGuiScreen.this.drawCenteredTextWithShadow(this.getMessage(), this.x + this.width / 2, this.y + 7, 0xFFFFFF);
            // toggle dot
            int dotX = module.isEnabled() ? this.x + this.width - 20 : this.x + 6;
            fill(dotX, this.y + 7, dotX + 12, this.y + 19, 0xFFFFFFFF);
            fill(dotX, this.y + 7, dotX + 12, this.y + 8, 0xFFFFFFFF);
        }

        @Override
        public void render(int mouseX, int mouseY, float delta) {
            render(mouseX, mouseY, delta, 0, 0, Integer.MAX_VALUE, Integer.MAX_VALUE);
        }
    }

}
