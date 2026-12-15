package com.example.visualsmod.client.gui;

import com.example.visualsmod.VisualsMod;
import com.example.visualsmod.modules.Module;
import com.example.visualsmod.modules.ModuleCategory;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Separate main-menu GUI (opened with Right-Shift on the title screen).
 * This is NOT the same as the in-game GUI. Glass look, smooth edges,
 * clean clicking, and module toggles that also apply in-game.
 */
public class MenuGuiScreen extends Screen {
    private final Screen parent;
    private ModuleCategory selectedCategory = ModuleCategory.RENDER;
    private int scroll = 0;

    private static final int PANEL_X = 80;
    private static final int PANEL_Y = 60;
    private static final int PANEL_W = 520;
    private static final int PANEL_H = 300;

    public MenuGuiScreen(Screen parent) {
        super(Text.literal("Visuals Mod — Menu"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        super.init();
        int catX = PANEL_X + 20;
        int catY = PANEL_Y + 16;
        int gap = 40;
        int i = 0;
        for (ModuleCategory cat : ModuleCategory.values()) {
            ButtonWidget b = ButtonWidget.builder(Text.literal(cat.label), btn -> {
                selectedCategory = cat;
            }).dimensions(catX, catY + i * gap, 110, 28).build();
            b.setSelected(selectedCategory == cat);
            addDrawableChild(b);
            i++;
        }

        // Done / close button
        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), btn -> {
            this.client.setScreen(parent);
        }).dimensions(this.width / 2 - 100, this.height - 40, 200, 30).build());
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
        List<Module> mods = VisualsMod.MODULES.stream()
                .filter(m -> m.getCategory() == selectedCategory)
                .collect(Collectors.toList());
        int max = Math.max(0, mods.size() * 32 - (PANEL_H - 50));
        scroll = (int) Math.clamp(scroll - (int) (amount * 20), 0, max);
        return true;
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_ESCAPE || keyCode == GLFW.GLFW_KEY_RIGHT_SHIFT) {
            this.client.setScreen(parent);
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public void render(int mouseX, int mouseY, float delta) {
        // dimmed menu background
        this.fillGradient(0, 0, this.width, this.height, 0x55000000, 0x77000000);

        drawCenteredTextWithShadow(this.textRenderer, Text.literal("Visuals Mod — Menu"), this.width / 2, PANEL_Y - 34, 0xFFFFFF);
        drawCenteredTextWithShadow(this.textRenderer, Text.literal("Glass UI • Smooth • User-friendly"), this.width / 2, PANEL_Y - 20, 0xAAAAAA);

        drawGlassPanel(PANEL_X, PANEL_Y, PANEL_W, PANEL_H);

        // category buttons (re-render to reflect selection)
        int catX = PANEL_X + 20;
        int catY = PANEL_Y + 16;
        int gap = 40;
        int i = 0;
        for (ModuleCategory cat : ModuleCategory.values()) {
            // find the existing button to update selected state
            for (var child : this.children) {
                if (child instanceof ButtonWidget b && b.getMessage().getString().equals(cat.label)) {
                    b.setSelected(selectedCategory == cat);
                    b.render(mouseX, mouseY, delta);
                }
            }
            i++;
        }

        int listX = PANEL_X + 140;
        int listY = PANEL_Y + 12;
        int listW = PANEL_W - 300;
        int listH = PANEL_H - 24;
        this.fill(listX, listY, listX + listW, listY + listH, 0x2A000000);

        List<Module> mods = VisualsMod.MODULES.stream()
                .filter(m -> m.getCategory() == selectedCategory)
                .collect(Collectors.toList());

        int y = listY + 8 - scroll;
        for (Module m : mods) {
            if (y + 30 < listY || y > listY + listH) { y += 32; continue; }
            boolean on = m.isEnabled();
            int col = on ? 0xFF00D4FF : 0x1FFFFFFF;
            boolean hovered = mouseX >= listX && mouseX < listX + listW && mouseY >= y && mouseY < y + 30;
            if (hovered) col = 0xFF33E0FF;

            // pill background
            fill(listX, y, listX + listW, y + 30, col | 0x1A000000);
            fill(listX, y, listX + listW, y + 1, col | 0x3A000000);
            drawCenteredTextWithShadow(Text.literal(m.getName() + "  [" + (on ? "ON" : "OFF") + "]"),
                    listX + listW / 2, y + 9, 0xFFFFFF);
            // toggle dot
            int dotX = on ? listX + listW - 22 : listX + 8;
            fill(dotX, y + 8, dotX + 14, y + 20, 0xFFFFFFFF);

            // click handling
            if (hovered && mouseWasClicked(mouseX, mouseY)) {
                m.toggle();
                VisualsMod.CONFIG.saveModuleState(m);
                if (m.isEnabled()) m.onEnable(); else m.onDisable();
            }
            y += 32;
        }

        // right info panel
        int sx = PANEL_X + PANEL_W - 170;
        int sy = PANEL_Y + 12;
        int sw = 150;
        int sh = PANEL_H - 24;
        drawGlassPanel(sx, sy, sw, sh);
        drawCenteredTextWithShadow(this.textRenderer, Text.literal("Selected"), sx + sw / 2, sy + 10, 0xFFFFFF);
        drawTextWrap(Text.literal("Toggle modules here.\nChanges apply live.\nR-Shift to close."), sx + 10, sy + 30, sw - 20, 0xDDDDDD);

        drawCenteredTextWithShadow(this.textRenderer, Text.literal("Right-Shift or ESC to close"), this.width / 2, this.height - 24, 0xAAAAAA);
    }

    private boolean mouseWasClicked(double mx, double my) {
        // detect left click this frame via client mouse state
        return this.client != null && this.client.mouse.wasLeftButtonClicked();
    }

    private void drawGlassPanel(int x, int y, int w, int h) {
        fillGradient(x - 2, y - 2, x + w + 2, y + h + 2, 0x30FFFFFF, 0x00FFFFFF);
        fillGradient(x, y, x + w, y + h, 0x7A1A1A1A, 0x5A1A1A1A);
        fill(x, y, x + w, y + 1, 0x80FFFFFF);
        fill(x, y + h - 1, x + w, y + h, 0x40FFFFFF);
        fill(x, y, x + 1, y + h, 0x60FFFFFF);
        fill(x + w - 1, y, x + w, y + h, 0x40FFFFFF);
    }

    private void drawTextWrap(Text text, int x, int y, int maxW, int color) {
        String[] lines = text.getString().split("\n");
        int cy = y;
        for (String line : lines) {
            this.textRenderer.drawWithShadow(Text.literal(line), x, cy, color);
            cy += 10;
        }
    }
}
