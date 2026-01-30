package com.example.examplemod.core.player;

import com.example.examplemod.capability.PlayerDataProvider;
import com.example.examplemod.core.birth.BirthContext;
import com.example.examplemod.core.birth.SpawnHandler;
import com.example.examplemod.network.NetworkHandler;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Random;

@Mod.EventBusSubscriber
public class BirthHandler {

    @SubscribeEvent
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent e) {

        if (!(e.getEntity() instanceof ServerPlayer sp)) return;

        sp.getCapability(PlayerDataProvider.DATA).ifPresent(data -> {

            if (data.getBornClass() != null) {
                NetworkHandler.sendToPlayer(sp);
                return;
            }

            PlayerClass cls = data.getPlayerClass();
            data.setBornClass(cls);
            data.setAge(10); // старт — ребёнок

            var r = java.util.concurrent.ThreadLocalRandom.current();

            switch (cls) {
                case SWORDSMAN -> {
                    data.setBodyHeight(1.7f + r.nextFloat() * 0.3f);
                    data.setBodyWidth(1.05f + r.nextFloat() * 0.15f);
                }
                case HYBRID -> {
                    data.setBodyHeight(1.5f + r.nextFloat() * 0.3f);
                    data.setBodyWidth(1.0f + r.nextFloat() * 0.1f);
                }
                case MAGE -> {
                    data.setBodyHeight(1.2f + r.nextFloat() * 0.3f);
                    data.setBodyWidth(0.95f + r.nextFloat() * 0.05f);
                }
            }

            ClassUtil.applyBaseStats(data.getStats(), cls);
            ClassUtil.apply(sp, true);

            BirthContext context = new BirthContext(cls);
            SpawnHandler.apply(sp, context);

            NetworkHandler.sendToPlayer(sp);

            sp.sendSystemMessage(
                    Component.literal("Ты родился как: " + cls.getName())
            );
        });
    }
}

