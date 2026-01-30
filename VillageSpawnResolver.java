package com.example.examplemod.core.birth;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.StructureTags;
import net.minecraft.world.level.block.state.BlockState;

public class VillageSpawnResolver {

    /**
     * Ищет безопасную точку спавна в деревне:
     * поднимаемся на +200 Y и спускаемся вниз
     */
    public static BlockPos findVillageSpawn(ServerLevel level, BlockPos origin) {

        BlockPos structurePos = level.findNearestMapStructure(
                StructureTags.VILLAGE,
                origin,
                500000,
                false
        );

        if (structurePos == null) {
            return null;
        }

        int x = structurePos.getX();
        int z = structurePos.getZ();

        // 🔥 поднимаемся ВЫСОКО НАД МИРОМ
        int startY = Math.min(
                level.getMaxBuildHeight() - 2,
                structurePos.getY() + 200
        );

        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos(x, startY, z);

        // ⬇️ идём ВНИЗ, пока не найдём землю + воздух
        for (int y = startY; y > level.getMinBuildHeight() + 2; y--) {
            pos.setY(y);

            BlockState feet = level.getBlockState(pos);
            BlockState below = level.getBlockState(pos.below());
            BlockState above = level.getBlockState(pos.above());

            // ✔ под ногами блок
            // ✔ в ногах и голове воздух
            if (feet.isAir() && above.isAir() && !below.isAir()) {
                return pos;
            }
        }

        // fallback — на всякий случай
        return structurePos.above(5);
    }
}
