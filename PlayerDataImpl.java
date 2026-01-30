package com.example.examplemod.capability;

import com.example.examplemod.core.player.PlayerClass;
import com.example.examplemod.core.player.PlayerStats;
import net.minecraft.nbt.CompoundTag;

public class PlayerDataImpl implements IPlayerData {

    // =================================================
    // КЛАССЫ
    // =================================================

    private PlayerClass bornClass = null;
    private PlayerClass playerClass = null;

    // =================================================
    // ТЕЛО
    // =================================================

    private float bodyHeight = 1.8f; // метры (логические)
    private float bodyWidth  = 1.0f;

    // =================================================
    // ВОЗРАСТ
    // =================================================

    private int age = 10;

    // =================================================
    // МАНА
    // =================================================

    private int mana = 0;
    private int maxMana = 0;

    // =================================================
    // РАНГ
    // =================================================

    private int rank = 1;
    private int rankExp = 0;

    // =================================================
    // СТАТЫ
    // =================================================

    private final PlayerStats stats = new PlayerStats();

    // =================================================
    // CLASS
    // =================================================

    @Override
    public PlayerClass getPlayerClass() {
        return playerClass;
    }

    @Override
    public void setPlayerClass(PlayerClass cls) {
        this.playerClass = cls;
    }

    @Override
    public PlayerClass getBornClass() {
        return bornClass;
    }

    @Override
    public void setBornClass(PlayerClass cls) {
        this.bornClass = cls;
    }

    // =================================================
    // ТЕЛО
    // =================================================

    @Override
    public float getBodyHeight() {
        return bodyHeight;
    }

    @Override
    public void setBodyHeight(float v) {
        this.bodyHeight = Math.max(0.5f, v);
    }

    @Override
    public float getBodyWidth() {
        return bodyWidth;
    }

    @Override
    public void setBodyWidth(float v) {
        this.bodyWidth = Math.max(0.5f, v);
    }

    // =================================================
    // ВОЗРАСТ
    // =================================================

    @Override
    public int getAge() {
        return age;
    }

    @Override
    public void setAge(int age) {
        this.age = Math.max(0, age);
    }

    // =================================================
    // МАНА
    // =================================================

    @Override
    public int getMana() {
        return mana;
    }

    @Override
    public void setMana(int v) {
        this.mana = Math.max(0, Math.min(v, maxMana));
    }

    @Override
    public int getMaxMana() {
        return maxMana;
    }

    @Override
    public void setMaxMana(int v) {
        this.maxMana = Math.max(0, v);
        if (mana > maxMana) {
            mana = maxMana;
        }
    }

    // =================================================
    // РАНГ
    // =================================================

    @Override
    public int getRank() {
        return rank;
    }

    @Override
    public void setRank(int v) {
        this.rank = Math.max(1, Math.min(9, v));
    }

    @Override
    public int getRankExp() {
        return rankExp;
    }

    @Override
    public void setRankExp(int v) {
        this.rankExp = Math.max(0, v);
    }

    // =================================================
    // СТАТЫ
    // =================================================

    @Override
    public PlayerStats getStats() {
        return stats;
    }

    // =================================================
    // NBT
    // =================================================

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();

        if (playerClass != null)
            tag.putString("class", playerClass.name());

        if (bornClass != null)
            tag.putString("born", bornClass.name());

        tag.putInt("age", age);
        tag.putInt("mana", mana);
        tag.putInt("maxMana", maxMana);
        tag.putInt("rank", rank);
        tag.putInt("rankExp", rankExp);

        tag.putFloat("bodyHeight", bodyHeight);
        tag.putFloat("bodyWidth", bodyWidth);

        tag.put("stats", stats.save());

        return tag;
    }

    @Override
    public void deserializeNBT(CompoundTag tag) {

        if (tag.contains("class"))
            playerClass = PlayerClass.valueOf(tag.getString("class"));

        if (tag.contains("born"))
            bornClass = PlayerClass.valueOf(tag.getString("born"));

        age = tag.getInt("age");
        mana = tag.getInt("mana");
        maxMana = tag.getInt("maxMana");
        rank = tag.getInt("rank");
        rankExp = tag.getInt("rankExp");

        bodyHeight = tag.getFloat("bodyHeight");
        bodyWidth = tag.getFloat("bodyWidth");

        if (tag.contains("stats"))
            stats.load(tag.getCompound("stats"));
    }
}
