package com.example.examplemod.core.player;

import com.example.examplemod.capability.PlayerDataProvider;
import net.minecraft.world.entity.player.Player;

public final class AgeGrowthUtil {

    private AgeGrowthUtil() {}

    public static final float VANILLA_HEIGHT = 1.8f;
    public static final float VANILLA_EYE = 1.62f;

    // ===============================
    // МАСШТАБ МОДЕЛИ
    // ===============================
    public static float getHeightScale(Player player) {
        return player.getCapability(PlayerDataProvider.DATA)
                .map(data -> data.getBodyHeight() / VANILLA_HEIGHT)
                .orElse(1.0f);
    }

    public static float getWidthScale(Player player) {
        return player.getCapability(PlayerDataProvider.DATA)
                .map(data -> {
                    float raw = data.getBodyWidth();
                    // ширина меняется мягче
                    return 1.0f + (raw - 1.0f) * 0.4f;
                })
                .orElse(1.0f);
    }

    // ===============================
    // ВЫСОТА ГЛАЗ (1 ЛИЦО)
    // ===============================
    public static float getEyeHeight(Player player) {
        return player.getCapability(PlayerDataProvider.DATA)
                .map(data -> {
                    float base =
                            VANILLA_EYE * (data.getBodyHeight() / VANILLA_HEIGHT);

                    return switch (data.getAgeStage()) {
                        case CHILD -> base * 0.65f;
                        case ADOLESCENT -> base * 0.85f;
                        case ADULT -> base;
                        case MASTER -> base * 0.98f;
                    };
                })
                .orElse(VANILLA_EYE);
    }
}
