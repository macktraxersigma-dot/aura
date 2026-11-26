package com.pulse;

import java.util.Properties;

public class KillAuraSettings {
    public boolean enabled = false;
    public float range = 3.0f;
    public float attackRange = 3.0f;

    // Режим: "FunTime FOV", "ReallyWorld", "FunTime 360", "FunSky", "SpookyTime", "HolyWorld"
    public String mode = "SpookyTime";

    // Цели
    public boolean targetPlayers = true;
    public boolean targetNaked = false;
    public boolean targetFriends = false;
    public boolean targetAnimals = false;
    public boolean targetMobs = false;

    // ESP mode: "Первый" / "Второй"
    public String espMode = "Первый";

    // Доп. настройки
    public boolean onlyCrits = false;
    public int minDelayMs = 110;
    public int maxDelayMs = 180;
    public float rotateSpeed = 0.15f;

    public void load(Properties p) {
        enabled = Boolean.parseBoolean(p.getProperty("killaura.enabled", "false"));
        range = Float.parseFloat(p.getProperty("killaura.range", "3.0"));
        attackRange = Float.parseFloat(p.getProperty("killaura.attackRange", "3.0"));
        mode = p.getProperty("killaura.mode", "SpookyTime");
        targetPlayers = Boolean.parseBoolean(p.getProperty("killaura.targets.players", "true"));
        targetNaked = Boolean.parseBoolean(p.getProperty("killaura.targets.naked", "false"));
        targetFriends = Boolean.parseBoolean(p.getProperty("killaura.targets.friends", "false"));
        targetAnimals = Boolean.parseBoolean(p.getProperty("killaura.targets.animals", "false"));
        targetMobs = Boolean.parseBoolean(p.getProperty("killaura.targets.mobs", "false"));
        espMode = p.getProperty("killaura.esp", "Первый");
        onlyCrits = Boolean.parseBoolean(p.getProperty("killaura.options.onlyCrits", "false"));
        minDelayMs = Integer.parseInt(p.getProperty("killaura.minDelay", "110"));
        maxDelayMs = Integer.parseInt(p.getProperty("killaura.maxDelay", "180"));
        rotateSpeed = Float.parseFloat(p.getProperty("killaura.rotateSpeed", "0.15"));
    }

    public void save(Properties p) {
        p.setProperty("killaura.enabled", String.valueOf(enabled));
        p.setProperty("killaura.range", String.valueOf(range));
        p.setProperty("killaura.attackRange", String.valueOf(attackRange));
        p.setProperty("killaura.mode", mode);
        p.setProperty("killaura.targets.players", String.valueOf(targetPlayers));
        p.setProperty("killaura.targets.naked", String.valueOf(targetNaked));
        p.setProperty("killaura.targets.friends", String.valueOf(targetFriends));
        p.setProperty("killaura.targets.animals", String.valueOf(targetAnimals));
        p.setProperty("killaura.targets.mobs", String.valueOf(targetMobs));
        p.setProperty("killaura.esp", espMode);
        p.setProperty("killaura.options.onlyCrits", String.valueOf(onlyCrits));
        p.setProperty("killaura.minDelay", String.valueOf(minDelayMs));
        p.setProperty("killaura.maxDelay", String.valueOf(maxDelayMs));
        p.setProperty("killaura.rotateSpeed", String.valueOf(rotateSpeed));
    }
}