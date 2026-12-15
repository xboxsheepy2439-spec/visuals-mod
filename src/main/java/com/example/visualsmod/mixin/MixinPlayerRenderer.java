package com.example.visualsmod.mixin;

import com.example.visualsmod.VisualsMod;
import com.example.visualsmod.modules.impl.ChinaHatModule;
import com.example.visualsmod.modules.impl.GlassPlayerModule;
import com.example.visualsmod.modules.impl.HaloModule;
import com.example.visualsmod.modules.impl.WingsModule;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.util.Tessellator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.entity.PlayerRenderer;
import net.minecraft.entity.player.PlayerEntity;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Hooks into PlayerRenderer to draw cosmetic extras on the player:
 * wings, 3D halo, china hat, and glass-player look.
 *
 * NOTE: Verify method names/signatures against yarn 1.21.11 mappings.
 * Time is sourced from the render tickDelta passed into render().
 */
@Mixin(PlayerRenderer.class)
public abstract class MixinPlayerRenderer {

    private static float time;

    @Inject(method = "render", at = @At("TAIL"), require = 1)
    private void onRenderTail(PlayerEntity entity, float yaw, float tickDelta,
                              MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, CallbackInfo ci) {
        time += tickDelta;
        if (!entity.isAlive()) return;

        Matrix4f matrix = matrices.peek().getPositionMatrix();

        // ---- 3D Halo ----
        if (VisualsMod.HALO != null && VisualsMod.HALO.isEnabled()) {
            renderHalo(matrix, entity.getX(), entity.getY(), entity.getZ(), time);
        }

        // ---- China Hat ----
        if (VisualsMod.CHINA_HAT != null && VisualsMod.CHINA_HAT.isEnabled()) {
            renderChinaHat(matrix, entity.getX(), entity.getY(), entity.getZ(), time);
        }

        // ---- Wings (placeholder geometry) ----
        if (VisualsMod.WINGS != null && VisualsMod.WINGS.isEnabled()) {
            renderWings(matrix, entity.getX(), entity.getY(), entity.getZ(), time);
        }

        // ---- Glass player look ----
        // TODO: implement translucent glass pass + edge outline via a second render pass.
        if (VisualsMod.GLASS_PLAYER != null && VisualsMod.GLASS_PLAYER.isEnabled()) {
            // placeholder: mark that glass player is active
        }
    }

    private void renderHalo(Matrix4f matrix, double x, double y, double z, float time) {
        HaloModule h = VisualsMod.HALO;
        float size = h.getSize();
        float r = h.getR(), g = h.getG(), b = h.getB();
        float angle = time * h.getSpeed();
        BufferBuilder b = Tessellator.getInstance().begin(VertexFormats.DEBUG_LINE_STRIP, VertexFormats.POSITION_COLOR);
        int rings = 3;
        for (int i = 1; i <= rings; i++) {
            float ring = i / (float) rings;
            float radius = size * ring;
            int segments = 32;
            for (int s = 0; s <= segments; s++) {
                float a = angle + (s / (float) segments) * (float) Math.PI * 2;
                float px = (float) x + (float) Math.cos(a) * radius;
                float pz = (float) z + (float) Math.sin(a) * radius;
                float py = (float) y + 1.2f + ring * 0.3f + (float) Math.sin(time * 2 + i) * 0.05f;
                b.vertex(matrix, px, py, pz).color(r, g, b, 0.8f).next();
            }
        }
        Tessellator.getInstance().draw();
    }

    private void renderChinaHat(Matrix4f matrix, double x, double y, double z, float time) {
        ChinaHatModule hat = VisualsMod.CHINA_HAT;
        float size = hat.getSize();
        float r = hat.getR(), g = hat.getG(), b = hat.getB();
        BufferBuilder b = Tessellator.getInstance().begin(VertexFormats.QUADS, VertexFormats.POSITION_COLOR);
        float brim = size * 0.5f;
        int seg = 24;
        for (int s = 0; s <= seg; s++) {
            float a1 = (s / (float) seg) * (float) Math.PI * 2;
            float a2 = ((s + 1) / (float) seg) * (float) Math.PI * 2;
            b.vertex(matrix, (float) x + (float) Math.cos(a1) * brim, (float) y + 1.5f, (float) z + (float) Math.sin(a1) * brim).color(r, g, b, 1f).next();
            b.vertex(matrix, (float) x + (float) Math.cos(a2) * brim, (float) y + 1.5f, (float) z + (float) Math.sin(a2) * brim).color(r, g, b, 1f).next();
        }
        Tessellator.getInstance().draw();
    }

    private void renderWings(Matrix4f matrix, double x, double y, double z, float time) {
        WingsModule w = VisualsMod.WINGS;
        float scale = w.getScale();
        float flap = (float) Math.sin(time * w.getFlapSpeed()) * 0.3f * scale;
        float r = number(w.getSetting("tint_r", 1.0f), 1f);
        float g = number(w.getSetting("tint_g", 1.0f), 1f);
        float bb = number(w.getSetting("tint_b", 1.0f), 1f);
        BufferBuilder b = Tessellator.getInstance().begin(VertexFormats.QUADS, VertexFormats.POSITION_COLOR);
        // left wing
        b.vertex(matrix, (float) x - 0.6f * scale, (float) y + 0.5f + flap, (float) z - 0.1f).color(r, g, bb, 0.9f).next();
        b.vertex(matrix, (float) x - 0.6f * scale, (float) y + 0.5f + flap, (float) z + 0.1f).color(r, g, bb, 0.9f).next();
        b.vertex(matrix, (float) x + 0.2f * scale, (float) y + 1.2f + flap, (float) z + 0.1f).color(r, g, bb, 0.9f).next();
        b.vertex(matrix, (float) x + 0.2f * scale, (float) y + 1.2f + flap, (float) z - 0.1f).color(r, g, bb, 0.9f).next();
        Tessellator.getInstance().draw();
    }

    private static float number(Object o, float def) {
        if (o instanceof Number n) return n.floatValue();
        return def;
    }
}
