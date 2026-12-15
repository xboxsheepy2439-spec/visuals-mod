package com.example.visualsmod.mixin;

import com.example.visualsmod.VisualsMod;
import com.example.visualsmod.modules.impl.BlockPlacePopModule;
import com.example.visualsmod.modules.impl.EnchantTintModule;
import com.example.visualsmod.modules.impl.GrassWindModule;
import net.minecraft.client.render.BlockRenderer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Hooks into BlockRenderer for:
 *  - Enchant tint override
 *  - Block place pop-in effect
 *  - Grass wind animation
 *
 * NOTE: Verify method names/signatures against yarn 1.21.11 mappings.
 */
@Mixin(BlockRenderer.class)
public abstract class MixinBlockRenderer {

    @Inject(method = "render", at = @At("HEAD"), require = 0)
    private void onRenderBlock(BlockState state, BlockPos pos, MatrixStack matrices,
                               VertexConsumerProvider vertexConsumers, int light, CallbackInfo ci) {
        // Enchant tint placeholder
        if (VisualsMod.ENCHANT_TINT != null && VisualsMod.ENCHANT_TINT.isEnabled()) {
            // TODO: override the enchantment glint color using ENCHANT_TINT settings
        }
        // Grass wind placeholder
        if (VisualsMod.GRASS_WIND != null && VisualsMod.GRASS_WIND.isEnabled()) {
            // TODO: offset grass vertices by wind using GRASS_WIND strength/speed
        }
    }

    @Inject(method = "render", at = @At("TAIL"), require = 0)
    private void onRenderBlockTail(BlockState state, BlockPos pos, MatrixStack matrices,
                                   VertexConsumerProvider vertexConsumers, int light, CallbackInfo ci) {
        // Block place pop-in placeholder
        if (VisualsMod.BLOCK_PLACE_POP != null && VisualsMod.BLOCK_PLACE_POP.isEnabled()) {
            // TODO: draw a scaling pop-in quad at recently placed block positions
        }
    }
}
