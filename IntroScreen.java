package com.example.examplemod.client.screen;

import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import com.example.examplemod.core.sound.ModSounds;
import com.example.examplemod.client.gui.RPGButton;
import com.mojang.blaze3d.systems.RenderSystem;
import com.example.examplemod.capability.PlayerDataProvider;
import com.example.examplemod.core.player.PlayerClass;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.resources.ResourceLocation;
public class IntroScreen extends Screen {


    private static final ResourceLocation BACK =
            new ResourceLocation("examplemod",
                    "textures/gui/backround.png");

    private static final ResourceLocation FOG =
            new ResourceLocation("examplemod",
                    "textures/gui/fog.png");

    private SoundInstance typingSound;
    private boolean typingStarted = false;
    private boolean typingStopped = false;
    private int lastCharCount = 0;
    private boolean musicStarted = false;
    private SoundInstance musicInstance;
    private float btnAlpha = 0f;
    private float btnOffset = 20f;
    private boolean showButton = false;
    private final Player player;
    private int ticks = 0;

    public IntroScreen(Player player) {
        super(Component.literal("Intro"));
        this.player = player;
    }

    @Override
    protected void init() {

        this.children().clear();

        if(!showButton) return; // 🔥 КЛЮЧЕВАЯ СТРОКА

        int w = this.width / 2;
        int h = this.height / 2;

        this.addRenderableWidget(
                new RPGButton(
                        w - 100,
                        h + 60,
                        200,
                        40,
                        Component.literal("Начать путь"),
                        b -> minecraft.setScreen(null)
                )
        );
    }



    @Override
    public void tick() {
        ticks++;
        if(showButton){
            btnAlpha = Math.min(1f, btnAlpha + 0.05f);
            btnOffset = Math.max(0f, btnOffset - 1f);
        }
    }

    @Override
    public void render(GuiGraphics g, int mx, int my, float pt) {

        renderFogBackground(g);
        renderParticles(g);
        renderRedGlow(g);

        if (player == null) return;

        if(showButton && this.renderables.isEmpty()){
            init();
        }
        if(ticks > 170 && !showButton){
            showButton = true;
            init();
        }

        if(ticks > 20 && !typingStarted){
            typingStarted = true;

            typingSound = SimpleSoundInstance.forUI(
                    ModSounds.INTRO_TYPE.get(),
                    50f
            );

            Minecraft.getInstance()
                    .getSoundManager()
                    .play(typingSound);
        }

        // останавливаем после последней строки
        if(ticks > 160 && typingStarted && !typingStopped){
            typingStopped = true;

            Minecraft.getInstance()
                    .getSoundManager()
                    .stop(typingSound);
        }

        if(!musicStarted){
            musicStarted = true;

            musicInstance = SimpleSoundInstance.forMusic(
                    ModSounds.INTRO_MUSIC.get()
            );

            Minecraft.getInstance()
                    .getSoundManager()
                    .play(musicInstance);
        }

        // ===== ФОН ПОД ТЕКСТ =====
        int boxW = 350;
        int boxH = 130;

        int bx = width / 2 - boxW / 2;
        int by = height / 2 - 80;

        g.fill(bx, by, bx + boxW, by + boxH, 0x88000000);

// верхняя светлая линия
        g.fill(bx, by, bx + boxW, by + 2, 0x55FFFFFF);
// верх
        g.fill(bx, by, bx + boxW, by + 2, 0x55FFFFFF);

// низ
        g.fill(bx, by + boxH - 2, bx + boxW, by + boxH, 0x55FFFFFF);

// левая сторона
        g.fill(bx, by, bx + 2, by + boxH, 0x55FFFFFF);

// правая сторона
        g.fill(bx + boxW - 2, by, bx + boxW, by + boxH, 0x55FFFFFF);

        player.getCapability(PlayerDataProvider.DATA)
                .ifPresent(data -> {

                    PlayerClass cls = data.getPlayerClass();

                    int x = width / 2;
                    int y = height / 2 - 50;

                    if (ticks > 20)
                        drawFade(g,
                                "Ты очнулся в неизвестном мире...",
                                x, y, ticks - 20);

                    if (ticks > 60)
                        drawFade(g,
                                "Возраст: " + data.getAge(),
                                x, y + 25, ticks - 60);

                    if (ticks > 100)
                        drawFade(g,
                                "Класс: " + cls.getName(),
                                x, y + 50, ticks - 100);

                    if (ticks > 140)
                        drawFade(g,
                                "Ранг: " + data.getRank(),
                                x, y + 75, ticks - 140);


                });

        super.render(g, mx, my, pt);
    }


    // ===== ПАРАЛЛАКС =====
    private void renderFogBackground(GuiGraphics g) {

        RenderSystem.setShaderTexture(0, BACK);

        int w = width;
        int h = height;



        g.blit(BACK,
                0, 0,
                0, 0,
                w, h,
                w, h);
    }

    private void renderParticles(GuiGraphics g) {

        for (int i = 0; i < 40; i++) {

            int x = (int) ((ticks * 3 + i * 50) % width);
            int y = (int) ((Math.sin(ticks * 0.02f + i) * 30)
                    + height / 2 + i * 10 % height);

            int size = 2 + (i % 3);

            g.fill(
                    x, y,
                    x + size, y + size,
                    0x88FFFFFF
            );
        }
    }

    // ===== FADE =====
    private void renderRedGlow(GuiGraphics g) {

        float pulse =
                (float) (Math.sin(ticks * 0.05f) * 0.5f + 0.5f);

        int alpha = (int) (pulse * 120);

        int color =
                (alpha << 24) | 0xAA0000;

        g.fill(
                0, 0,
                width, height,
                color
        );
    }

    private void drawFade(
            GuiGraphics g,
            String text,
            int x, int y,
            int t){

        int maxChars = text.length();
        int shown = Math.min(maxChars, t / 2);

        String visible =
                text.substring(0, shown);

        // звук печати
        if(shown > lastCharCount){
            lastCharCount = shown;

        }

        float scale = 1.9f;

        g.pose().pushPose();
        g.pose().translate(x, y, 0);
        g.pose().scale(scale, scale, 1);

        int gold = 0xFFDDB35A;
        int outline = 0xFF000000;

        // обводка
        g.drawCenteredString(font, visible, 1, 1, outline);
        g.drawCenteredString(font, visible, -1, 1, outline);
        g.drawCenteredString(font, visible, 1, -1, outline);
        g.drawCenteredString(font, visible, -1, -1, outline);

        g.drawCenteredString(font, visible, 0, 0, gold);

        g.pose().popPose();
    }


    @Override
    public void removed() {
        super.removed();
        Minecraft.getInstance()
                .getSoundManager()
                .stop(
                        null,
                        net.minecraft.sounds.SoundSource.MUSIC
                );
    }


}
