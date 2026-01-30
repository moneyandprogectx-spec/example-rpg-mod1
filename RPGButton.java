package com.example.examplemod.client.gui;

import com.example.examplemod.core.sound.ModSounds;
import net.minecraft.client.Minecraft;
import com.example.examplemod.core.sound.ModSounds;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class RPGButton extends Button {

    private static final ResourceLocation NORMAL =
            new ResourceLocation("examplemod",
                    "textures/gui/btn_normal.png");

    private static final ResourceLocation HOVER =
            new ResourceLocation("examplemod",
                    "textures/gui/btn_hover.png");

    private static final ResourceLocation PRESSED =
            new ResourceLocation("examplemod",
                    "textures/gui/btn_pressed.png");

    private boolean pressed = false;

    public RPGButton(int x, int y, int w, int h,
                     Component text, OnPress press) {
        super(x, y, w, h, text, press, DEFAULT_NARRATION);
    }

    // ===== ОТСЛЕЖИВАЕМ НАЖАТИЕ =====
    @Override
    public boolean mouseClicked(double mx, double my, int btn) {
        if(isHovered()){
            pressed = true;

            Minecraft.getInstance().player.playSound(
                    ModSounds.INTRO_CLICK.get(),
                    0.7f, 1f
            );

        }
        return super.mouseClicked(mx, my, btn);
    }

    @Override
    public boolean mouseReleased(double mx, double my, int btn) {
        pressed = false;
        return super.mouseReleased(mx, my, btn);
    }

    @Override
    public void renderWidget(GuiGraphics g, int mx, int my, float pt) {

        boolean hover = isHovered();

        ResourceLocation tex = NORMAL;

        if(pressed)
            tex = PRESSED;
        else if(hover)
            tex = HOVER;

        RenderSystem.setShaderTexture(0, tex);

        // КНОПКА (без подсветки)
        g.blit(
                tex,
                getX(), getY(),
                0,0,
                width,height,
                width,height
        );

        // ===== ТЕКСТ =====
        int gold = 0xFFE6B800;
        int shadow = 0xFF3A2A00;

        float scale = 1.5f;

        int centerX = getX() + width / 2;
        int centerY = getY() + height / 2-6;

        g.pose().pushPose();
        g.pose().translate(centerX, centerY, 0);
        g.pose().scale(scale, scale, 1);

        // тень
        g.drawCenteredString(
                Minecraft.getInstance().font,
                getMessage(),
                1, 1,
                shadow
        );

        // основной текст
        g.drawCenteredString(
                Minecraft.getInstance().font,
                getMessage(),
                0, 0,
                gold
        );

        g.pose().popPose();
    }
}
