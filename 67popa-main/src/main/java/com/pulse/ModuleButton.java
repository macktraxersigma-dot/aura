package com.pulse;

import com.pulse.KillAuraSettingsScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

/**
 * Кастомная кнопка модуля в меню Pulse.
 * ЛКМ (0) — вызывает onPress (вкл/выкл модуль).
 * ПКМ (1) — открывает экран настроек конкретного модуля.
 */
public class ModuleButton extends ButtonWidget {

    private final Runnable onToggle;
    private final Runnable onSettings;

    public ModuleButton(int x, int y, int width, int height, Text message,
                        Runnable onToggle, Runnable onSettings) {
        super(x, y, width, height, message, btn -> {}, DEFAULT_NARRATION_SUPPLIER);
        this.onToggle = onToggle;
        this.onSettings = onSettings;
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!this.isValidClick(mouseX, mouseY)) {
            return false;
        }

        if (button == 0) { // ЛКМ — вкл/выкл
            this.onToggle.run();
            this.playDownSound(MinecraftClient.getInstance().getSoundManager());
            return true;
        }

        if (button == 1) { // ПКМ — настройки
            this.onSettings.run();
            this.playDownSound(MinecraftClient.getInstance().getSoundManager());
            return true;
        }

        return false;
    }
}