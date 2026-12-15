package com.example.visualsmod.mixin;

import com.example.visualsmod.VisualsMod;
import com.example.visualsmod.modules.impl.HaloModule;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.util.Tessellator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.entity.LivingEntity;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Draws the 3D halo above other living entities when the Halo module is on.
 *
 * NOTE: Verify method names/signatures against yarn 1.21.11 mappings.
 */
@Mixin(LivingEntityRenderer.class)
public abstract class MixinLivingEntityRenderer {

    private static float time;

    @Inject(method = "render", at = @At("TAIL"), require = 1)
    private void onRenderTail(LivingEntity entity, float yaw, float tickDelta,
                              MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, CallbackInfo ci) {
        time += tickDelta;
        if (!entity.isAlive()) return;
        if (VisualsMod.HALO == null || !VisualsMod.HALO.isEnabled()) return;

        Matrix4f matrix = matrices.peek().getPositionMatrix();
        double x = entity.getX(), y = entity.getY(), z = entity.getZ();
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
                float py = (float) y + entity.getStandingEyeHeight() + 0.3f + ring * 0.3f + (float) Math.sin(time * 2 + i) * 0.05f;
                b.vertex(matrix, px, py, pz).color(r, g, b, 0.8f).next();
            }
        }
        Tessellator.getInstance().draw();
    }
}
