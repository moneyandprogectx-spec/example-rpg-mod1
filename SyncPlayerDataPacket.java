package com.example.examplemod.network;

import com.example.examplemod.capability.PlayerDataProvider;
import net.minecraft.client.Minecraft;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class SyncPlayerDataPacket {

    private final CompoundTag nbt;

    public SyncPlayerDataPacket(CompoundTag nbt) {
        this.nbt = nbt;
    }

    // СЕРИАЛИЗАЦИЯ (запись)
    public static void encode(SyncPlayerDataPacket pkt, FriendlyByteBuf buf) {
        buf.writeNbt(pkt.nbt);
    }

    // ДЕСЕРИАЛИЗАЦИЯ (чтение)
    public static SyncPlayerDataPacket decode(FriendlyByteBuf buf) {
        return new SyncPlayerDataPacket(buf.readNbt());
    }

    // ОБРАБОТКА ПАКЕТА
    public static void handle(SyncPlayerDataPacket pkt, Supplier<NetworkEvent.Context> ctx) {

        ctx.get().enqueueWork(() -> {

            // КЛИЕНТ
            if (Minecraft.getInstance().player == null) return;

            Minecraft.getInstance().player
                    .getCapability(PlayerDataProvider.DATA)
                    .ifPresent(data -> data.deserializeNBT(pkt.nbt));
        });

        ctx.get().setPacketHandled(true);
    }
}
