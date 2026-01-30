package com.example.examplemod.core.player;

import com.example.examplemod.capability.PlayerDataProvider;
import com.example.examplemod.network.NetworkHandler;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.FORGE)
public class AgeHandler {

    // 10 минут игрового времени (3600 тиков = 3 мин, 12000 = 10 мин)
    private static final int TICKS_PER_YEAR = 120;

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent e) {

        if (e.phase != TickEvent.Phase.END) return;
        if (!(e.player instanceof ServerPlayer sp)) return;

        sp.getCapability(PlayerDataProvider.DATA).ifPresent(data -> {

            long time = sp.level().getGameTime();

            // каждый "год"
            if (time % TICKS_PER_YEAR == 0) {

                data.setAge(data.getAge() + 1);

                // сообщение игроку
                sp.sendSystemMessage(
                        Component.literal("Возраст теперь: " + data.getAge())
                );

                // синхронизация
                NetworkHandler.sendToPlayer(sp);
            }
        });
    }
}
