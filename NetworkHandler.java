package com.example.examplemod.network;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.capability.PlayerDataProvider;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.PacketDistributor;

public class NetworkHandler {

    public static void sendToPlayer(ServerPlayer player) {
        player.getCapability(PlayerDataProvider.DATA).ifPresent(data -> {

            CompoundTag tag = data.serializeNBT();

            ExampleMod.CHANNEL.send(
                    PacketDistributor.PLAYER.with(() -> player),
                    new SyncPlayerDataPacket(tag)
            );
        });
    }
}
