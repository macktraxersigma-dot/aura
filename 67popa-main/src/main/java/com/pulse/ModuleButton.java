package com.pulse;

import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class ModuleButton extends ButtonWidget {

    private final Runnable onToggle;
    private final Runnable onSettings;

    public ModuleButton(
            int x,
            int y,
            int width,
            int height,
            net.minecraft.text.Text message,
            Runnable onToggle,
            Runnable onSettings
    ) {
        super(
                x,
                y,
                width,
                height,
                message,
                btn -> {
                },
                DEFAULT_NARRATION_SUPPLIER
        );

        this.onToggle = onToggle;
        this.onSettings = onSettings;
    }

    @Override
    protected void drawIcon(
            DrawContext context,
            int mouseX,
            int mouseY,
            float deltaTicks
    ) {
        // У кнопки нет отдельной иконки.
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        if (!this.active || !this.visible) {
            return false;
        }

        if (!this.isMouseOver(click.x(), click.y())) {
            return false;
        }

        if (click.button() == 0) {
            onToggle.run();
            return true;
        }

        if (click.button() == 1) {
            onSettings.run();
            return true;
        }

        return false;
    }
}
