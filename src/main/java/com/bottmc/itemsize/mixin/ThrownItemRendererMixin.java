package com.bottmc.itemsize.mixin;

import com.bottmc.itemsize.PearlFlag;
import com.bottmc.itemsize.ItemSize;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.client.renderer.entity.state.ThrownItemRenderState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ThrownItemRenderer.class})
public class ThrownItemRendererMixin {
    @Inject(method={"extractRenderState(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/client/renderer/entity/state/ThrownItemRenderState;F)V"}, at={@At(value="TAIL")})
    private void itemsize$mark(Entity entity, ThrownItemRenderState state, float partialTick, CallbackInfo ci) {
        ((PearlFlag) (Object) state).itemsize$setPearl(entity instanceof ThrownEnderpearl);
    }

    @Inject(method={"submit"}, at={@At(value="INVOKE", target="Lcom/mojang/blaze3d/vertex/PoseStack;pushPose()V", shift=At.Shift.AFTER)})
    private void itemsize$scale(CallbackInfo ci, @Local(argsOnly=true) ThrownItemRenderState state, @Local(argsOnly=true) PoseStack poseStack) {
        if (((PearlFlag) (Object) state).itemsize$isPearl()) {
            float s = Math.max(ItemSize.pearl, 0.001f);
            poseStack.scale(s, s, s);
        }
    }
}
