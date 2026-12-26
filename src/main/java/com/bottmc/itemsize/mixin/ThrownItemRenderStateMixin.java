package com.bottmc.itemsize.mixin;

import com.bottmc.itemsize.PearlFlag;
import net.minecraft.client.renderer.entity.state.ThrownItemRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(value={ThrownItemRenderState.class})
public class ThrownItemRenderStateMixin
implements PearlFlag {
    @Unique
    private boolean itemsize$pearl;

    @Override
    public void itemsize$setPearl(boolean pearl) {
        this.itemsize$pearl = pearl;
    }

    @Override
    public boolean itemsize$isPearl() {
        return this.itemsize$pearl;
    }
}
