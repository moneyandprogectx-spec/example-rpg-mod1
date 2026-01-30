package com.example.examplemod.core.birth;

import com.example.examplemod.core.player.PlayerClass;

public class BirthContext {

    private final PlayerClass playerClass;

    public BirthContext(PlayerClass playerClass) {
        this.playerClass = playerClass;
    }

    public PlayerClass getPlayerClass() {
        return playerClass;
    }
}
