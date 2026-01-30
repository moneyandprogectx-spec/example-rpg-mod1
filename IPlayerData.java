package com.example.examplemod.capability;

import com.example.examplemod.core.player.PlayerClass;
import net.minecraft.nbt.CompoundTag;
import com.example.examplemod.core.player.PlayerStats;
import com.example.examplemod.core.player.AgeStage;


public interface IPlayerData {

    // ===== ТЕКУЩИЙ КЛАСС =====
    PlayerClass getPlayerClass();
    void setPlayerClass(PlayerClass cls);

    float getBodyHeight();   // базовый рост (1.2–2.0)
    void setBodyHeight(float v);

    float getBodyWidth();    // базовая ширина
    void setBodyWidth(float v);


    int getRank();
    void setRank(int v);

    int getRankExp();
    void setRankExp(int v);

    PlayerStats getStats();

    // ===== КЛАСС ПРИ РОЖДЕНИИ =====
    PlayerClass getBornClass();
    void setBornClass(PlayerClass cls);

    int getAge();
    void setAge(int age);

    default AgeStage getAgeStage() {
        return AgeStage.fromAge(getAge());
    }

    // ===== МАНА =====
    int getMana();
    void setMana(int v);

    int getMaxMana();
    void setMaxMana(int v);

    // ===== NBT =====
    CompoundTag serializeNBT();
    void deserializeNBT(CompoundTag nbt);
    // === age ==

}
