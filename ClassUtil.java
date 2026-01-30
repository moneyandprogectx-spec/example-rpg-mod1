package com.example.examplemod.core.player;

import com.example.examplemod.capability.PlayerDataProvider;
import com.example.examplemod.network.NetworkHandler;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;

/**
 * ClassUtil — ЦЕНТР RPG-ФОРМУЛ.
 *
 * Отвечает за:
 *  - стартовые статы при рождении
 *  - применение RPG-статов к Minecraft-атрибутам
 *  - расчёт и контроль маны
 *
 * ❗ НЕ хранит состояние
 * ❗ НЕ занимается прогрессией
 */
public final class ClassUtil {

    private ClassUtil() {}

    // =================================================
    // БАЗОВЫЕ СТАТЫ ПРИ РОЖДЕНИИ
    // =================================================

    public static void applyBaseStats(PlayerStats stats, PlayerClass cls) {

        // Полный сброс
        stats.reset();

        switch (cls) {
            case MAGE -> {
                stats.setStrength(1);
                stats.setAgility(2);
                stats.setEndurance(2);
                stats.setIntelligence(6);
                stats.setVitality(2);
            }
            case SWORDSMAN -> {
                stats.setStrength(6);
                stats.setAgility(3);
                stats.setEndurance(5);
                stats.setIntelligence(0); // ❗ принципиально
                stats.setVitality(4);
            }
            case HYBRID -> {
                stats.setStrength(4);
                stats.setAgility(3);
                stats.setEndurance(3);
                stats.setIntelligence(3);
                stats.setVitality(3);
            }
        }
    }

    // =================================================
    // ПРИМЕНЕНИЕ СТАТОВ К ИГРОКУ
    // =================================================

    public static void apply(Player player, boolean resetAttributes) {

        player.getCapability(PlayerDataProvider.DATA).ifPresent(data -> {

            PlayerStats stats = data.getStats();
            PlayerClass cls = data.getPlayerClass();

            // =================================================
            // СБРОС АТРИБУТОВ (если нужно)
            // =================================================

            if (resetAttributes) {
                resetAttribute(player, Attributes.MAX_HEALTH, 20.0D);
                resetAttribute(player, Attributes.ATTACK_DAMAGE, 1.0D);
                resetAttribute(player, Attributes.MOVEMENT_SPEED, 0.1D);
            }

            // =================================================
            // АТРИБУТЫ (RPG → MC)
            // =================================================

            double maxHealth =
                    20.0D
                            + stats.getEndurance() * 2.0D
                            + stats.getVitality();

            double attackDamage =
                    1.0D + stats.getStrength() * 0.8D;

            double movementSpeed =
                    Math.min(0.1D + stats.getAgility() * 0.003D, 0.25D);

            setAttribute(player, Attributes.MAX_HEALTH, maxHealth);
            setAttribute(player, Attributes.ATTACK_DAMAGE, attackDamage);
            setAttribute(player, Attributes.MOVEMENT_SPEED, movementSpeed);

            // =================================================
            // МАНА (ТОЛЬКО ОТ КЛАССА + ИНТЕЛЛЕКТА)
            // =================================================

            if (!cls.isMage()) {
                // ❌ не маг — нет маны вообще
                data.setMaxMana(0);
                data.setMana(0);
            } else {
                int intelligence = Math.max(0, stats.getIntelligence());
                int maxMana = intelligence * 50;

                data.setMaxMana(maxMana);

                if (data.getMana() <= 0) {
                    data.setMana(maxMana / 2);
                } else if (data.getMana() > maxMana) {
                    data.setMana(maxMana);
                }
            }

            // =================================================
            // СИНХРОНИЗАЦИЯ (ТОЛЬКО СЕРВЕР)
            // =================================================

            if (player instanceof ServerPlayer sp && !player.level().isClientSide) {
                NetworkHandler.sendToPlayer(sp);
            }
        });


    }

    // =================================================
    // ВСПОМОГАТЕЛЬНЫЕ МЕТОДЫ
    // =================================================

    private static void resetAttribute(Player player, Attribute attr, double value) {
        if (player.getAttribute(attr) != null) {
            player.getAttribute(attr).setBaseValue(value);
        }
    }

    private static void setAttribute(Player player, Attribute attr, double value) {
        if (player.getAttribute(attr) != null) {
            player.getAttribute(attr).setBaseValue(value);
        }
    }
}
