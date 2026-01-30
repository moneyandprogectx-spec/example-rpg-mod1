package com.example.examplemod.client.hud;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.capability.PlayerDataProvider;
import com.example.examplemod.core.player.PlayerClass;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Player;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(
        modid = ExampleMod.MODID,
        value = Dist.CLIENT
)
public class ManaBarRenderer {

    @SubscribeEvent
    public static void render(RenderGuiOverlayEvent.Post e){

        // Рисуем поверх хотбара
        if(e.getOverlay() != VanillaGuiOverlay.HOTBAR.type())
            return;

        Minecraft mc = Minecraft.getInstance();
        Player p = mc.player;
        if(p == null) return;

        p.getCapability(PlayerDataProvider.DATA)
                .ifPresent(data -> {

                    PlayerClass cls = data.getPlayerClass();

                    // МЕЧНИКУ НЕ ПОКАЗЫВАЕМ
                    if(cls == PlayerClass.SWORDSMAN)
                        return;

                    int mana = data.getMana();
                    int max = data.getMaxMana();

                    // если нет маны — не рисуем
                    if(mana <= 0) return;

                    int sw = mc.getWindow().getGuiScaledWidth();
                    int sh = mc.getWindow().getGuiScaledHeight();

                    // ПРАВЫЙ НИЖНИЙ УГОЛ
                    int x = sw - 110;
                    int y = sh - 50;

                    GuiGraphics g = e.getGuiGraphics();

                    // ФОН
                    g.fill(x, y, x+100, y+10, 0xAA000000);

                    // ПОЛОСКА
                    int w =
                            (int)((mana/(float)max)*100);

                    g.fill(x, y, x+w, y+10, 0xFF00AAFF);

                    // ТЕКСТ
                    g.drawString(
                            mc.font,
                            mana + "/" + max,
                            x + 35,
                            y - 10,
                            0x00FFFF,
                            true
                    );
                });
    }
}

