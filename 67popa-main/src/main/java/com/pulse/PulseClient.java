package com.pulse;

import com.pulse.modules.killaura.KillAuraModule;
import com.pulse.modules.killaura.KillAuraSettings;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

import java.io.*;
import java.util.Properties;

public class PulseClient implements ClientModInitializer {
    public static KillAuraSettings killAuraSettings = new KillAuraSettings();
    public static KillAuraModule killAuraModule;
    private static final File CONFIG = new File("config/pulse-visual.properties");

    @Override
    public void onInitializeClient() {
        loadConfig();
        killAuraModule = new KillAuraModule(killAuraSettings);

        // Right Shift — открыть меню
        KeyBinding openMenu = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.pulse.menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, "category.pulse"));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenu.wasPressed()) {
                client.setScreen(new PulseScreen());
            }
            killAuraModule.tick();
        });
    }

    private static void loadConfig() {
        if (!CONFIG.exists()) return;
        try (InputStream in = new FileInputStream(CONFIG)) {
            Properties p = new Properties();
            p.load(in);
            killAuraSettings.load(p);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void saveConfig() {
        Properties p = new Properties();
        killAuraSettings.save(p);
        CONFIG.getParentFile().mkdirs();
        try (OutputStream out = new FileOutputStream(CONFIG)) {
            p.store(out, "Pulse Visual config");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}