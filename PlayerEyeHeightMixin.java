package com.example.examplemod.mixin;

import com.example.examplemod.core.player.AgeGrowthUtil;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class PlayerEyeHeightMixin {

    @Inject(
            method = "getEyeHeight(Lnet/minecraft/world/entity/Pose;)F",
            at = @At("HEAD"),
            cancellable = true
    )
    private void examplemod$overrideEyeHeight(
            Pose pose,
            CallbackInfoReturnable<Float> cir
    ) {
        Player self = (Player) (Object) this;
        cir.setReturnValue(AgeGrowthUtil.getEyeHeight(self));
    }
}
