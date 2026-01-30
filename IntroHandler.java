package com.example.examplemod.client;

import com.example.examplemod.client.screen.IntroScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = Dist.CLIENT)
public class IntroHandler {

    @SubscribeEvent
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent e){

        Player p = e.getEntity();

        if(p == null) return;

        if(p.getPersistentData()
                .getBoolean("intro_done")) return;

        Minecraft.getInstance().setScreen(
                new IntroScreen(p)
        );

        p.getPersistentData()
                .putBoolean("intro_done", true);
    }
}
