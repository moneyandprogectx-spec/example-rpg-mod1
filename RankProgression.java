package com.example.examplemod.core.rank;

import com.example.examplemod.core.player.PlayerClass;

/**
 * RankProgression — формулы EXP для повышения ранга.
 *
 * КЛЮЧЕВАЯ ИДЕЯ:
 * - ГИБРИД качается БЫСТРЕЕ всех
 * - МАГ — стандартный темп
 * - МЕЧНИК — самый медленный, но сильный
 */
public final class RankProgression {

    private RankProgression() {}

    /**
     * Сколько EXP нужно для следующего ранга
     *
     * @param rank текущий ранг
     * @param cls класс игрока
     * @return требуемый EXP
     */
    public static int expForNext(int rank, PlayerClass cls) {

        // Базовая формула роста (плавная, масштабируемая)
        int base = 100 + rank * 50;

        // Классовая скорость прогрессии
        return switch (cls) {
            case HYBRID -> (int) (base * 0.75);   // 🔥 самый быстрый рост
            case MAGE -> (int) (base * 1.0);      // стандарт
            case SWORDSMAN -> (int) (base * 1.15); // самый медленный
        };
    }
}
