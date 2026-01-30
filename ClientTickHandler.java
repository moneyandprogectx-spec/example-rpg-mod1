package com.example.examplemod.client;

import com.example.examplemod.client.keybind.ModKeybinds;
import com.example.examplemod.client.screen.CharacterScreen;
import net.minecraft.client.Minecraft;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = net.minecraftforge.api.distmarker.Dist.CLIENT)
public class ClientTickHandler {

    private static boolean wasPressed = false;

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent e) {
        if (e.phase != TickEvent.Phase.END) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        boolean pressed = ModKeybinds.OPEN_CHARACTER.isDown();

        if (pressed && !wasPressed) {
            mc.setScreen(new CharacterScreen(mc.player));
        }

        wasPressed = pressed;
    }
}
