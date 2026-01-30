package com.example.examplemod.client.render;

import com.example.examplemod.core.player.AgeGrowthUtil;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.EntityEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = Dist.CLIENT)
public class PlayerEyeHeightHandler {

    @SubscribeEvent
    public static void onEyeHeight(EntityEvent.Size event) {

        if (!(event.getEntity() instanceof Player player)) return;

        float newEye = AgeGrowthUtil.getEyeHeight(player);

        event.setNewEyeHeight(newEye);
    }
}
