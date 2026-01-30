package com.example.examplemod.core.birth;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

public class SpawnHandler {

    public static void apply(ServerPlayer player, BirthContext context) {

        ServerLevel level = player.serverLevel();

        BlockPos spawnPos = VillageSpawnResolver.findVillageSpawn(
                level,
                player.blockPosition()
        );

        if (spawnPos == null) {
            // fallback — стандартный спавн мира
            BlockPos fallback = level.getSharedSpawnPos();
            player.teleportTo(
                    level,
                    fallback.getX() + 0.5,
                    fallback.getY(),
                    fallback.getZ() + 0.5,
                    player.getYRot(),
                    player.getXRot()
            );
            return;
        }

        player.teleportTo(
                level,
                spawnPos.getX() + 0.5,
                spawnPos.getY(),
                spawnPos.getZ() + 0.5,
                player.getYRot(),
                player.getXRot()
        );
    }
}
