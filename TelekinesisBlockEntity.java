package com.example.examplemod.telekinesis.entity;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.nbt.CompoundTag;

public class TelekinesisBlockEntity extends Entity {

    private BlockState block;
    private boolean thrown;

    public TelekinesisBlockEntity(
            EntityType<? extends TelekinesisBlockEntity> t,
            Level l) {
        super(t, l);
    }

    public void setBlock(BlockState s){
        block = s;
    }

    public BlockState getBlock(){
        return block;
    }

    public void setThrown(boolean v){
        thrown = v;
    }

    @Override
    protected void defineSynchedData(){}

    @Override
    protected void readAdditionalSaveData(
            CompoundTag tag){
        thrown = tag.getBoolean("Thrown");
    }

    @Override
    protected void addAdditionalSaveData(
            CompoundTag tag){
        tag.putBoolean("Thrown", thrown);
    }
}


