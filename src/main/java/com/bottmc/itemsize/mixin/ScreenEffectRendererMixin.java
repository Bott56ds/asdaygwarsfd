package com.bottmc.itemsize.mixin;

import com.bottmc.itemsize.ItemSize;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value={ScreenEffectRenderer.class})
public class ScreenEffectRendererMixin {
    @WrapOperation(method={"submitItemActivationAnimation", "renderItemActivationAnimation"}, at={@At(value="INVOKE", target="Lcom/mojang/blaze3d/vertex/PoseStack;scale(FFF)V")})
    private void itemsize$scalePop(PoseStack poseStack, float x, float y, float z, Operation<Void> original) {
        float s = Math.max(ItemSize.pop, 0.001f);
        original.call(new Object[]{poseStack, Float.valueOf(x * s), Float.valueOf(y * s), Float.valueOf(z * s)});
    }
}
