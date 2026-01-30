package com.example.examplemod.core.sound;

import com.example.examplemod.ExampleMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModSounds {

    public static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, ExampleMod.MODID);

    public static final RegistryObject<SoundEvent> INTRO_TYPE =
            register("intro_type");

    public static final RegistryObject<SoundEvent> INTRO_CLICK =
            register("intro_click");

    public static final RegistryObject<SoundEvent> INTRO_MUSIC =
            register("intro_music");

    private static RegistryObject<SoundEvent> register(String id){
        return SOUNDS.register(id,
                () -> SoundEvent.createVariableRangeEvent(
                        new ResourceLocation(ExampleMod.MODID, id)));
    }
}
