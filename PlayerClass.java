package com.example.examplemod.core.player;

public enum PlayerClass {

    MAGE("Маг"),
    SWORDSMAN("Мечник"),
    HYBRID("Гибрид");



    private final String name;

    PlayerClass(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public boolean isMage(){
        return this == MAGE || this == HYBRID;
    }

    public boolean isSword(){
        return this == SWORDSMAN || this == HYBRID;
    }
}
