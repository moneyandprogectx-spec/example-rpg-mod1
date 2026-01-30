package com.example.examplemod.capability;

import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraftforge.common.capabilities.*;
import net.minecraftforge.common.util.*;
import javax.annotation.*;

public class PlayerDataProvider
        implements ICapabilityProvider, INBTSerializable<CompoundTag> {

    public static final Capability<IPlayerData> DATA =
            CapabilityManager.get(new CapabilityToken<>() {});

    private final IPlayerData data = new PlayerDataImpl();
    private final LazyOptional<IPlayerData> opt =
            LazyOptional.of(() -> data);

    @Override
    public <T> LazyOptional<T> getCapability(
            Capability<T> cap, Direction side) {

        return cap == DATA
                ? opt.cast()
                : LazyOptional.empty();
    }

    @Override
    public CompoundTag serializeNBT() {
        return data.serializeNBT();
    }

    @Override
    public void deserializeNBT(CompoundTag tag) {
        data.deserializeNBT(tag);
    }
}
