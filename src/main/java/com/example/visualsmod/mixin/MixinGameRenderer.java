package com.example.visualsmod.mixin;

import com.example.visualsmod.VisualsMod;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.SimpleProgram;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderSystem;
import net.minecraft.client.util.Window;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Hooks into GameRenderer for:
 *  - Motion blur post-process (1-5x strength)
 *  - Client-only aspect ratio (render viewport)
 *
 * NOTE: Verify the exact injected method name/signature against yarn 1.21.11
 * mappings before building. The per-frame draw method on GameRenderer is
 * commonly named {@code draw(float tickDelta, boolean limitFps)} but may differ.
 */
@Mixin(GameRenderer.class)
public abstract class MixinGameRenderer {

    private static SimpleProgram MOTION_BLUR_PROGRAM;
    private static Framebuffer PREV_FRAME_BUFFER;

    private static void ensureShader() {
        if (MOTION_BLUR_PROGRAM == null) {
            try {
                MOTION_BLUR_PROGRAM = new SimpleProgram(
                        RenderSystem::assertOnRenderThread,
                        RenderSystem::assertOnRenderThread,
                        "visualsmod:motion_blur");
            } catch (Exception e) {
                VisualsMod.LOGGER.warn("Failed to load motion_blur shader", e);
            }
        }
        if (PREV_FRAME_BUFFER == null) {
            Window window = MinecraftClient.getInstance().getWindow();
            PREV_FRAME_BUFFER = new Framebuffer(window.getFramebufferWidth(),
                    window.getFramebufferHeight(), false);
        }
    }

    /**
     * Motion blur post-process: blends the current frame with the previous frame.
     * Call this each frame after the 3D world has been drawn (but before the GUI).
     */
    public static void renderMotionBlur(float tickDelta) {
        if (!VisualsMod.MOTION_BLUR.isEnabled() || MOTION_BLUR_PROGRAM == null || PREV_FRAME_BUFFER == null) {
            return;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        float strength = Math.clamp(VisualsMod.MOTION_BLUR.getStrength(), 1.0f, 5.0f);

        RenderSystem.enableBlend();
        RenderSystem.blendFuncSeparate(
                RenderSystem.SourceFactor.SRC_ALPHA,
                RenderSystem.DestFactor.ONE_MINUS_SRC_ALPHA,
                RenderSystem.SourceFactor.ONE,
                RenderSystem.DestFactor.ONE_MINUS_SRC_ALPHA);

        MOTION_BLUR_PROGRAM.use();
        MOTION_BLUR_PROGRAM.setSampler("u_texture", 0);
        MOTION_BLUR_PROGRAM.setSampler("u_previous", 1);
        MOTION_BLUR_PROGRAM.setFloat("u_strength", strength);
        MOTION_BLUR_PROGRAM.setFloat("u_time", (float) (client.getTime() * 0.05));

        RenderSystem.activeTexture(1);
        PREV_FRAME_BUFFER.colorTexture.bind();
        RenderSystem.activeTexture(0);

        drawFullscreenQuad();

        MOTION_BLUR_PROGRAM.unuse();
        RenderSystem.disableBlend();

        // copy current framebuffer into the previous framebuffer
        try {
            PREV_FRAME_BUFFER.bindWrite(true);
            client.getFramebuffer().bindRead();
            RenderSystem.blitFramebuffer(
                    client.getFramebuffer().textureWidth,
                    client.getFramebuffer().textureHeight,
                    0, 0, windowWidth(), windowHeight(),
                    0, 0, windowWidth(), windowHeight(),
                    0x00004000, // GL_COLOR_BUFFER_BIT
                    0x2600      // GL_NEAREST
            );
            PREV_FRAME_BUFFER.unbind();
        } catch (Throwable t) {
            VisualsMod.LOGGER.warn("Motion blur framebuffer copy skipped", t);
        }
        client.getFramebuffer().bindWrite(true);
    }

    private static int windowWidth() {
        return MinecraftClient.getInstance().getWindow().getFramebufferWidth();
    }
    private static int windowWidth(Window w) { return w.getFramebufferWidth(); }
    private static int windowHeight() {
        return MinecraftClient.getInstance().getWindow().getFramebufferHeight();
    }

    private static void drawFullscreenQuad() {
        MinecraftClient client = MinecraftClient.getInstance();
        int w = windowWidth();
        int h = windowHeight();
        var tessellator = net.minecraft.client.util.Tessellator.getInstance();
        var buffer = tessellator.begin(net.minecraft.client.render.VertexFormats.QUADS,
                net.minecraft.client.render.BufferBuilder.DEFAULT);
        buffer.vertex(0, h, 0).texture(0, 1).normal(0, 0, 1).color(255, 255, 255, 255).next();
        buffer.vertex(0, 0, 0).texture(0, 0).normal(0, 0, 1).color(255, 255, 255, 255).next();
        buffer.vertex(w, 0, 0).texture(1, 0).normal(0, 0, 1).color(255, 255, 255, 255).next();
        buffer.vertex(w, h, 0).texture(1, 1).normal(0, 0, 1).color(255, 255, 255, 255).next();
        tessellator.draw();
    }

    /**
     * Client-only aspect ratio: restricts the render viewport so the *client*
     * window shows a chosen aspect ratio without touching the user's PC desktop.
     */
    public static void applyAspectRatio() {
        if (!VisualsMod.ASPECT_RATIO.isEnabled()) return;
        Window window = MinecraftClient.getInstance().getWindow();
        int w = window.getFramebufferWidth();
        int h = window.getFramebufferHeight();
        int aw = VisualsMod.ASPECT_RATIO.getWidth();
        int ah = VisualsMod.ASPECT_RATIO.getHeight();
        float target = (float) aw / ah;
        float current = (float) w / h;
        int vw, vh, vx, vy;
        if (current > target) {
            vh = h; vw = (int) (vh * target);
        } else {
            vw = w; vh = (int) (vw / target);
        }
        vx = (w - vw) / 2;
        vy = (h - vh) / 2;
        RenderSystem.viewport(vx, vy, vw, vh);
    }

    // ------------------------------------------------------------------ Hooks
    @Inject(method = "draw", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/render/LevelRenderer;draw()V",
            shift = At.Shift.AFTER), require = 1)
    private void onDrawLevel(float tickDelta, boolean limitFps, CallbackInfo ci) {
        renderMotionBlur(tickDelta);
        applyAspectRatio();
    }
}
