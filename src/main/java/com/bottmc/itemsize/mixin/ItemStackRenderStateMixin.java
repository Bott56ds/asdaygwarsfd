package com.bottmc.itemsize.mixin;

import com.bottmc.itemsize.ItemSize;
import com.bottmc.itemsize.SizeFlag;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ItemStackRenderState.class})
public class ItemStackRenderStateMixin
implements SizeFlag {
    @Unique
    private int itemsize$type;

    @Override
    public void itemsize$setType(int type) {
        this.itemsize$type = type;
    }

    @Inject(method={"submit"}, at={@At(value="HEAD")})
    private void itemsize$push(CallbackInfo ci, @Local(argsOnly=true) PoseStack poseStack) {
        if (this.itemsize$type != 0) {
            float s = Math.max(this.itemsize$type == 1 ? ItemSize.apple : this.itemsize$type == 2 ? ItemSize.totem : ItemSize.pearl, 0.001f);
            poseStack.pushPose();
            poseStack.scale(s, s, s);
        }
    }

    @Inject(method={"submit"}, at={@At(value="RETURN")})
    private void itemsize$pop(CallbackInfo ci, @Local(argsOnly=true) PoseStack poseStack) {
        if (this.itemsize$type != 0) {
            poseStack.popPose();
        }
    }
}
