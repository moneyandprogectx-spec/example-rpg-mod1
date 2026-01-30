package com.example.examplemod.abilities;

import net.minecraft.world.entity.player.Player;
import com.example.examplemod.capability.PlayerDataProvider;

public class AbilityRegistry {

    public static void unlockAbilities(Player player){
        player.getCapability(PlayerDataProvider.DATA).ifPresent(data -> {

            int rank = data.getRank();

            if(rank >= 2){
                // Telekinesis
            }

            if(rank >= 4){
                // EarthAbility
            }
        });
    }
}
