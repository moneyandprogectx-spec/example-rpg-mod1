package com.example.examplemod.client.screen;

import com.example.examplemod.capability.PlayerDataProvider;
import com.example.examplemod.core.player.PlayerClass;
import com.example.examplemod.core.player.PlayerStats;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

public class CharacterScreen extends Screen {

    private final Player player;

    public CharacterScreen(Player player) {
        super(Component.literal("Character"));
        this.player = player;
    }

    @Override
    public void render(GuiGraphics g, int mx, int my, float pt) {
        this.renderBackground(g);

        if (player != null) {
            player.getCapability(PlayerDataProvider.DATA).ifPresent(data -> {

                PlayerClass cls = data.getPlayerClass();
                PlayerStats stats = data.getStats();

                int x = 40;
                int y = 40;

                g.drawString(font, "Класс: " + cls.getName(), x, y, 0xFFFFFF);
                g.drawString(font, "Возраст: " + data.getAge(), x, y + 12, 0xFFFFFF);
                g.drawString(font, "Ранг: " + data.getRank(), x, y + 24, 0xFFFFFF);

                g.drawString(font, "Сила: " + stats.getStrength(), x, y + 48, 0xFFD700);
                g.drawString(font, "Ловкость: " + stats.getAgility(), x, y + 60, 0xFFD700);
                g.drawString(font, "Выносливость: " + stats.getEndurance(), x, y + 72, 0xFFD700);
                g.drawString(font, "Интеллект: " + stats.getIntelligence(), x, y + 84, 0xFFD700);
                g.drawString(font, "Живучесть: " + stats.getVitality(), x, y + 96, 0xFFD700);
            });
        }

        super.render(g, mx, my, pt);
    }
}
