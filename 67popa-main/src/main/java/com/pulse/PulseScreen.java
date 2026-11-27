package com.pulse;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class PulseScreen extends Screen {

    public PulseScreen() {
        super(Text.literal("Pulse Visual"));
    }

    @Override
    protected void init() {
        int x = this.width / 2 - 100;
        int y = this.height / 2 - 60;

        addDrawableChild(
                new ModuleButton(
                        x,
                        y,
                        200,
                        20,
                        Text.literal(
                                "KillAura: "
                                        + (PulseClient.killAuraSettings.enabled
                                        ? "ON"
                                        : "OFF")
                        ),
                        () -> {
                            PulseClient.killAuraSettings.enabled =
                                    !PulseClient.killAuraSettings.enabled;

                            PulseClient.saveConfig();

                            this.clearAndInit();
                        },
                        () -> {
                            if (this.client != null) {
                                this.client.setScreen(
                                        new KillAuraSettingsScreen()
                                );
                            }
                        }
                )
        );
    }

    @Override
    public void render(
            DrawContext ctx,
            int mouseX,
            int mouseY,
            float delta
    ) {
        this.renderBackground(ctx, mouseX, mouseY, delta);

        ctx.drawCenteredTextWithShadow(
                this.textRenderer,
                this.title,
                this.width / 2,
                20,
                0xFFFFFF
        );

        super.render(ctx, mouseX, mouseY, delta);
    }
}
