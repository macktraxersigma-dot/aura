package com.pulse;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class KillAuraModule {
    private final MinecraftClient mc = MinecraftClient.getInstance();
    private final Random random = new Random();
    private final KillAuraSettings settings;

    private long lastAttack = 0;

    public KillAuraModule(KillAuraSettings settings) {
        this.settings = settings;
    }

    public void tick() {
        if (!settings.enabled) {
            return;
        }

        ClientPlayerEntity player = mc.player;

        if (player == null || mc.world == null) {
            return;
        }

        long now = System.currentTimeMillis();

        int delayRange = Math.max(
                1,
                settings.maxDelayMs - settings.minDelayMs
        );

        long delay = settings.minDelayMs
                + random.nextInt(delayRange);

        if (now - lastAttack < delay) {
            return;
        }

        Entity target = pickTarget(player);

        if (target == null) {
            return;
        }

        double dist = player.squaredDistanceTo(target);
        double attackRangeSq =
                settings.attackRange * settings.attackRange;

        rotateTo(player, target);

        if (dist <= attackRangeSq) {
            if (settings.onlyCrits) {
                if (player.getVelocity().y >= 0
                        || player.isOnGround()) {
                    return;
                }
            }

            if (mc.interactionManager != null) {
                mc.interactionManager.attackEntity(player, target);
                player.swingHand(Hand.MAIN_HAND);
                lastAttack = now;
            }
        }
    }

    private Entity pickTarget(ClientPlayerEntity player) {
        double rangeSq = settings.range * settings.range;

        List<Entity> candidates =
                StreamSupport.stream(
                                mc.world.getEntities().spliterator(),
                                false
                        )
                        .filter(e -> e instanceof LivingEntity)
                        .filter(e -> e != player && e.isAlive())
                        .filter(e -> player.squaredDistanceTo(e) <= rangeSq)
                        .filter(this::isValidTarget)
                        .sorted(
                                Comparator.comparingDouble(
                                        player::squaredDistanceTo
                                )
                        )
                        .collect(Collectors.toList());

        return candidates.isEmpty()
                ? null
                : candidates.get(0);
    }

    private boolean isValidTarget(Entity entity) {
        if (entity instanceof PlayerEntity player) {
            if (!settings.targetPlayers) {
                return false;
            }

            if (!settings.targetFriends && isFriend(player)) {
                return false;
            }

            if (settings.targetNaked && hasArmor(player)) {
                return false;
            }

            return true;
        }

        if (entity instanceof AnimalEntity) {
            return settings.targetAnimals;
        }

        if (entity instanceof MobEntity) {
            return settings.targetMobs;
        }

        return false;
    }

    private boolean isFriend(PlayerEntity player) {
        return false;
    }

    private boolean hasArmor(PlayerEntity player) {
        for (ItemStack stack : player.getInventory().armor) {
            if (!stack.isEmpty()) {
                return true;
            }
        }

        return false;
    }

    private void rotateTo(
            ClientPlayerEntity player,
            Entity target
    ) {
        Vec3d eye = player.getEyePos();

        Vec3d aim = target.getEntityPos().add(
                0,
                target.getHeight() * 0.5,
                0
        );

        double dx = aim.x - eye.x;
        double dy = aim.y - eye.y;
        double dz = aim.z - eye.z;

        double dist = Math.sqrt(dx * dx + dz * dz);

        float targetYaw = (float) (
                Math.toDegrees(Math.atan2(dz, dx)) - 90.0
        );

        float targetPitch = (float) (
                -Math.toDegrees(Math.atan2(dy, dist))
        );

        float yaw = player.getYaw();
        float pitch = player.getPitch();

        float newYaw =
                yaw + (targetYaw - yaw) * settings.rotateSpeed;

        float newPitch =
                pitch + (targetPitch - pitch) * settings.rotateSpeed;

        newPitch = MathHelper.clamp(
                newPitch,
                -90.0f,
                90.0f
        );

        player.setYaw(newYaw);
        player.setPitch(newPitch);
    }
}
