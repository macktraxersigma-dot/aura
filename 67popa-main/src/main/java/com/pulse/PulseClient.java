package com.pulse;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

import java.io.*;
import java.util.Properties;

public class PulseClient implements ClientModInitializer {
    public static KillAuraSettings killAuraSettings = new KillAuraSettings();
    public static KillAuraModule killAuraModule;

    private static final File CONFIG =
            new File("config/pulse-visual.properties");

    @Override
    public void onInitializeClient() {
        loadConfig();

        killAuraModule = new KillAuraModule(killAuraSettings);

        KeyBinding openMenu = KeyBindingHelper.registerKeyBinding(
                new KeyBinding(
                        "key.pulse.menu",
                        InputUtil.Type.KEYSYM,
                        GLFW.GLFW_KEY_RIGHT_SHIFT,
                        KeyBinding.Category.create(
                                Identifier.of("pulse", "main")
                        )
                )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenu.wasPressed()) {
                client.setScreen(new PulseScreen());
            }

            if (killAuraModule != null) {
                killAuraModule.tick();
            }
        });
    }

    private static void loadConfig() {
        if (!CONFIG.exists()) {
            return;
        }

        try (InputStream in = new FileInputStream(CONFIG)) {
            Properties properties = new Properties();
            properties.load(in);
            killAuraSettings.load(properties);
        } catch (IOException | RuntimeException e) {
            e.printStackTrace();
        }
    }

    public static void saveConfig() {
        Properties properties = new Properties();
        killAuraSettings.save(properties);

        File parent = CONFIG.getParentFile();

        if (parent != null) {
            parent.mkdirs();
        }

        try (OutputStream out = new FileOutputStream(CONFIG)) {
            properties.store(out, "Pulse Visual config");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
