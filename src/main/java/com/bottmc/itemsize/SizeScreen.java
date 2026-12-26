package com.bottmc.itemsize;

import java.util.Locale;
import java.util.function.Consumer;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class SizeScreen extends Screen {
    public SizeScreen() {
        super(Component.literal("Item Size"));
    }

    @Override
    protected void init() {
        int x = width / 2 - 100;
        int y = height / 2;
        slider(x, y - 56, "Golden Apple", ItemSize.apple, 1, v -> ItemSize.apple = v);
        slider(x, y - 32, "Totem in Hand", ItemSize.totem, 1, v -> ItemSize.totem = v);
        slider(x, y - 8, "Totem Pop", ItemSize.pop, 2, v -> ItemSize.pop = v);
        slider(x, y + 16, "Ender Pearl", ItemSize.pearl, 3, v -> ItemSize.pearl = v);
        addRenderableWidget(Button.builder(Component.literal("Reset"), b -> {
            ItemSize.apple = ItemSize.totem = ItemSize.pop = ItemSize.pearl = 1.0f;
            rebuildWidgets();
        }).bounds(x, y + 46, 98, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Done"), b -> onClose()).bounds(x + 102, y + 46, 98, 20).build());
    }

    private void slider(int x, int y, String name, float start, int max, Consumer<Float> set) {
        addRenderableWidget(new AbstractSliderButton(x, y, 200, 20, Component.empty(), (double) start / max) {
            {
                updateMessage();
            }

            private float scaled() {
                return Math.round(value * max * 100.0) / 100.0f;
            }

            @Override
            protected void updateMessage() {
                setMessage(Component.literal(String.format(Locale.ROOT, "%s: %.2fx", name, scaled())));
            }

            @Override
            protected void applyValue() {
                set.accept(scaled());
            }
        });
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mouseX, int mouseY, float delta) {
        g.fill(width / 2 - 112, height / 2 - 86, width / 2 + 112, height / 2 + 78, -1341124588);
        g.fill(width / 2 - 112, height / 2 - 86, width / 2 + 112, height / 2 - 84, -14275);
        super.extractRenderState(g, mouseX, mouseY, delta);
        g.centeredText(font, title, width / 2, height / 2 - 75, -1);
    }

    @Override
    public void removed() {
        ItemSize.save();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
