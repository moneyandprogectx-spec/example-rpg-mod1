package com.example.examplemod.capability;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.core.player.ClassUtil;
import com.example.examplemod.core.player.PlayerClass;
import com.example.examplemod.network.NetworkHandler;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.server.level.ServerPlayer;

import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Random;

@Mod.EventBusSubscriber(
        modid = ExampleMod.MODID,
        bus = Mod.EventBusSubscriber.Bus.FORGE
)
public class CapabilityEvents {

    private static final ResourceLocation ID =
            new ResourceLocation(ExampleMod.MODID,"data");

    // ================= ПРИКРЕПЛЯЕМ =================
    @SubscribeEvent
    public static void attach(AttachCapabilitiesEvent<Entity> e){

        if(!(e.getObject() instanceof Player)) return;

        PlayerDataProvider prov = new PlayerDataProvider();
        e.addCapability(ID, prov);
    }

    // ================= ВЫДАЁМ КЛАСС =================
    @SubscribeEvent
    public static void onFirstJoin(PlayerEvent.PlayerLoggedInEvent e){

        if(!(e.getEntity() instanceof ServerPlayer sp)) return;

        sp.getCapability(PlayerDataProvider.DATA).ifPresent(data -> {

            if(data.getBornClass() != null) return;

            PlayerClass cls = rollClass();

            data.setBornClass(cls);
            data.setPlayerClass(cls);

            ClassUtil.applyBaseStats(data.getStats(), cls);

            ClassUtil.apply(sp, true);

            NetworkHandler.sendToPlayer(sp);

            System.out.println("NEW PLAYER -> " + cls);
        });
    }

    private static PlayerClass rollClass(){

        Random r = new Random();
        int v = r.nextInt(1_000_000);

        if(v == 0) return PlayerClass.HYBRID;

        return r.nextBoolean()
                ? PlayerClass.MAGE
                : PlayerClass.SWORDSMAN;
    }

    // ================= КОПИРОВАНИЕ ПРИ СМЕРТИ =================
    @SubscribeEvent
    public static void onClone(PlayerEvent.Clone e){

        if(!e.isWasDeath()) return;

        e.getOriginal().reviveCaps();
        e.getEntity().reviveCaps();

        e.getOriginal()
                .getCapability(PlayerDataProvider.DATA)
                .ifPresent(oldData -> {

                    e.getEntity()
                            .getCapability(PlayerDataProvider.DATA)
                            .ifPresent(newData -> {

                                System.out.println("CLONE COPY -> " + oldData.getPlayerClass());

                                newData.setBornClass(oldData.getBornClass());
                                newData.setPlayerClass(oldData.getPlayerClass());
                                newData.setMana(oldData.getMana());
                                newData.setMaxMana(oldData.getMaxMana());
                                newData.setAge(oldData.getAge());
                            });
                });

        e.getOriginal().invalidateCaps();
    }

    // ================= РЕСПАВН =================
    @SubscribeEvent
    public static void onRespawn(PlayerEvent.PlayerRespawnEvent e){

        if(!(e.getEntity() instanceof ServerPlayer sp)) return;

        sp.getCapability(PlayerDataProvider.DATA)
                .ifPresent(data -> {

                    System.out.println(
                            "RESPAWN -> класс: " + data.getPlayerClass());

                    ClassUtil.apply(sp, true);
                    NetworkHandler.sendToPlayer(sp);
                });
    }
}


