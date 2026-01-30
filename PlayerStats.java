package com.example.examplemod.core.player;

import net.minecraft.nbt.CompoundTag;

/**
 * PlayerStats — ЧИСТОЕ ХРАНИЛИЩЕ RPG-СТАТОВ.
 *
 * ❗ НЕ имеет базовых значений
 * ❗ НЕ знает про классы
 * ❗ НЕ создаёт статы "из воздуха"
 *
 * Все стартовые значения ОБЯЗАНЫ задаваться
 * через ClassUtil при рождении персонажа.
 */
public class PlayerStats {

    private int strength;
    private int agility;
    private int endurance;
    private int intelligence;
    private int vitality;

    // =================================================
    // GETTERS
    // =================================================

    public int getStrength() {
        return strength;
    }

    public int getAgility() {
        return agility;
    }

    public int getEndurance() {
        return endurance;
    }

    public int getIntelligence() {
        return intelligence;
    }

    public int getVitality() {
        return vitality;
    }

    // =================================================
    // ADDERS — ДЛЯ ПРОГРЕССИИ (РАНГИ, ВОЗРАСТ, БОГИ)
    // =================================================

    public void addStrength(int value) {
        strength = Math.max(0, strength + value);
    }

    public void addAgility(int value) {
        agility = Math.max(0, agility + value);
    }

    public void addEndurance(int value) {
        endurance = Math.max(0, endurance + value);
    }

    public void addIntelligence(int value) {
        intelligence = Math.max(0, intelligence + value);
    }

    public void addVitality(int value) {
        vitality = Math.max(0, vitality + value);
    }

    // =================================================
    // SETTERS — ИСПОЛЬЗУЮТСЯ ТОЛЬКО ПРИ РОЖДЕНИИ
    // (ClassUtil.applyBaseStats)
    // =================================================

    public void setStrength(int value) {
        strength = Math.max(0, value);
    }

    public void setAgility(int value) {
        agility = Math.max(0, value);
    }

    public void setEndurance(int value) {
        endurance = Math.max(0, value);
    }

    public void setIntelligence(int value) {
        intelligence = Math.max(0, value);
    }

    public void setVitality(int value) {
        vitality = Math.max(0, value);
    }

    // =================================================
    // СБРОС (ИСПОЛЬЗУЕТСЯ ПРИ РОЖДЕНИИ / ПЕРЕСОЗДАНИИ)
    // =================================================

    public void reset() {
        strength = 0;
        agility = 0;
        endurance = 0;
        intelligence = 0;
        vitality = 0;
    }

    // =================================================
    // NBT
    // =================================================
    public void forceIntelligence(int value) {
        this.intelligence = Math.max(0, value);
    }

    public CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        tag.putInt("Strength", strength);
        tag.putInt("Agility", agility);
        tag.putInt("Endurance", endurance);
        tag.putInt("Intelligence", intelligence);
        tag.putInt("Vitality", vitality);
        return tag;
    }

    public void load(CompoundTag tag) {
        strength = tag.getInt("Strength");
        agility = tag.getInt("Agility");
        endurance = tag.getInt("Endurance");
        intelligence = tag.getInt("Intelligence");
        vitality = tag.getInt("Vitality");
    }
}
