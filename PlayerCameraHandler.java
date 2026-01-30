package com.example.examplemod.client.render;

import com.example.examplemod.core.player.AgeGrowthUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = Dist.CLIENT)
public class PlayerCameraHandler {

    @SubscribeEvent
    public static void onRenderLevel(RenderLevelStageEvent event) {

        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_SKY) return;

        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;

        if (player == null) return;
        if (!mc.options.getCameraType().isFirstPerson()) return;

        float vanillaEye = AgeGrowthUtil.VANILLA_EYE;
        float realEye = AgeGrowthUtil.getEyeHeight(player);

        float offset = vanillaEye - realEye;
        if (Math.abs(offset) < 0.01f) return;

        event.getPoseStack().translate(0.0F, -offset, 0.0F);
    }
}
