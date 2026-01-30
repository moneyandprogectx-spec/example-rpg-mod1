package com.example.examplemod.core.birth;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

import java.util.HashMap;
import java.util.Map;

public class SpawnRegistry {

    private static final Map<String, SpawnPoint> SPAWNS = new HashMap<>();

    static {
        // === ВРЕМЕННО, ДЛЯ ТЕСТА ===
        SPAWNS.put("village_1",
                new SpawnPoint(Level.OVERWORLD, new BlockPos(100, 70, 100)));

        SPAWNS.put("village_2",
                new SpawnPoint(Level.OVERWORLD, new BlockPos(-200, 72, 350)));
    }

    public static SpawnPoint get(String origin) {
        return SPAWNS.get(origin);
    }
}
