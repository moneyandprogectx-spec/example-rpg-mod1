package com.example.examplemod.client.render;

import com.example.examplemod.core.player.AgeGrowthUtil;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = Dist.CLIENT)
public class PlayerGrowthRenderer {

    @SubscribeEvent
    public static void onRenderPlayerPre(RenderPlayerEvent.Pre event) {

        Player player = event.getEntity();
        PoseStack poseStack = event.getPoseStack();

        float height = AgeGrowthUtil.getHeightScale(player);
        float width  = AgeGrowthUtil.getWidthScale(player);

        poseStack.pushPose();
        poseStack.scale(width, height, width);
    }

    @SubscribeEvent
    public static void onRenderPlayerPost(RenderPlayerEvent.Post event) {
        event.getPoseStack().popPose();
    }
}
