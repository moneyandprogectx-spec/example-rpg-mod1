package com.example.examplemod.earth;

import net.minecraft.world.level.block.state.BlockState;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class EarthData {

    private static final Map<UUID, BlockState> DATA = new HashMap<>();

    public static boolean has(UUID id){
        return DATA.containsKey(id);
    }

    public static BlockState get(UUID id){
        return DATA.get(id);
    }

    public static void set(UUID id, BlockState state){
        DATA.put(id,state);
    }

    public static void clear(UUID id){
        DATA.remove(id);
    }
}
