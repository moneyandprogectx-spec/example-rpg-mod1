package com.example.examplemod.core.rank;

import com.example.examplemod.capability.PlayerDataProvider;
import com.example.examplemod.core.player.AgeStage;
import com.example.examplemod.core.player.ClassUtil;
import com.example.examplemod.core.player.PlayerClass;
import com.example.examplemod.core.player.PlayerStats;
import net.minecraft.server.level.ServerPlayer;

/**
 * RankManager — управление ранговой прогрессией.
 *
 * Учитывает:
 *  - возраст игрока
 *  - класс
 *  - ограничения статов
 */
public final class RankManager {

    private RankManager() {}

    // =================================================
    // ДОБАВЛЕНИЕ EXP РАНГА
    // =================================================
    public static void addRankExp(ServerPlayer player, int baseExp) {

        player.getCapability(PlayerDataProvider.DATA).ifPresent(data -> {

            int rank = data.getRank();
            int exp  = data.getRankExp();

            PlayerClass cls = data.getPlayerClass();
            AgeStage stage  = data.getAgeStage();

            // ===== МНОЖИТЕЛЬ ВОЗРАСТА =====
            float ageMultiplier = switch (stage) {
                case CHILD -> 0.5f;
                case ADOLESCENT -> 0.8f;
                case ADULT -> 1.0f;
                case MASTER -> 0.7f;
            };

            int finalExp = Math.round(baseExp * ageMultiplier);
            exp += finalExp;

            int needed = RankProgression.expForNext(rank, cls);

            // ===== ПОВЫШЕНИЕ РАНГА =====
            if (exp >= needed) {
                exp -= needed;
                rank++;

                data.setRank(rank);
                applyRankBonus(player);
            }

            data.setRankExp(exp);
        });
    }

    // =================================================
    // БОНУСЫ ЗА РАНГ
    // =================================================
    private static void applyRankBonus(ServerPlayer player) {

        player.getCapability(PlayerDataProvider.DATA).ifPresent(data -> {

            PlayerStats stats = data.getStats();
            PlayerClass cls   = data.getPlayerClass();

            // ===== БАЗОВЫЙ ПРИРОСТ (ВСЕМ) =====
            stats.addEndurance(1);
            stats.addVitality(1);

            // ===== КЛАССОВЫЙ ПРИРОСТ =====
            switch (cls) {
                case MAGE -> {
                    stats.addIntelligence(2);
                    stats.addAgility(1);
                }
                case HYBRID -> {
                    stats.addStrength(1);
                    stats.addAgility(1);
                    stats.addIntelligence(1);
                }
                case SWORDSMAN -> {
                    stats.addStrength(2);
                    stats.addAgility(1);
                    // ❌ интеллект принципиально НЕ растёт
                }
            }

            // ===== ПЕРЕСЧЁТ АТРИБУТОВ =====
            ClassUtil.apply(player, false);
        });
    }
}
