package com.pulse;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.text.Text;

public class KillAuraSettingsScreen extends Screen {

    private final KillAuraSettings s =
            PulseClient.killAuraSettings;

    public KillAuraSettingsScreen() {
        super(Text.literal("KillAura Settings"));
    }

    @Override
    protected void init() {
        int x = this.width / 2 - 100;
        int y = 40;

        addDrawableChild(
                new SliderWidget(
                        x,
                        y,
                        200,
                        20,
                        Text.literal("Дистанция: " + s.range),
                        s.range / 6.0
                ) {
                    @Override
                    protected void updateMessage() {
                        s.range = (float) (this.value * 6.0);

                        setMessage(
                                Text.literal(
                                        "Дистанция: "
                                                + String.format("%.1f", s.range)
                                )
                        );
                    }

                    @Override
                    protected void applyValue() {
                    }
                }
        );

        addDrawableChild(
                ButtonWidget.builder(
                        Text.literal(
                                "Только криты: "
                                        + (s.onlyCrits ? "ON" : "OFF")
                        ),
                        btn -> {
                            s.onlyCrits = !s.onlyCrits;

                            btn.setMessage(
                                    Text.literal(
                                            "Только криты: "
                                                    + (s.onlyCrits ? "ON" : "OFF")
                                    )
                            );
                        }
                ).dimensions(x, y + 30, 200, 20).build()
        );

        addDrawableChild(
                ButtonWidget.builder(
                        Text.literal(
                                "Игроки: "
                                        + (s.targetPlayers ? "ON" : "OFF")
                        ),
                        btn -> {
                            s.targetPlayers = !s.targetPlayers;

                            btn.setMessage(
                                    Text.literal(
                                            "Игроки: "
                                                    + (s.targetPlayers ? "ON" : "OFF")
                                    )
                            );
                        }
                ).dimensions(x, y + 60, 200, 20).build()
        );

        addDrawableChild(
                ButtonWidget.builder(
                        Text.literal(
                                "Голые: "
                                        + (s.targetNaked ? "ON" : "OFF")
                        ),
                        btn -> {
                            s.targetNaked = !s.targetNaked;

                            btn.setMessage(
                                    Text.literal(
                                            "Голые: "
                                                    + (s.targetNaked ? "ON" : "OFF")
                                    )
                            );
                        }
                ).dimensions(x, y + 90, 200, 20).build()
        );

        addDrawableChild(
                ButtonWidget.builder(
                        Text.literal("Сохранить"),
                        btn -> {
                            PulseClient.saveConfig();

                            if (this.client != null) {
                                this.client.setScreen(new PulseScreen());
                            }
                        }
                ).dimensions(x, y + 140, 200, 20).build()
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
