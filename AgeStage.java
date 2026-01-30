package com.example.examplemod.core.player;

public enum AgeStage {

    CHILD(10, 13),
    ADOLESCENT(14, 17),
    ADULT(18, 39),
    MASTER(40, 200);

    private final int min;
    private final int max;

    AgeStage(int min, int max) {
        this.min = min;
        this.max = max;
    }

    public static float ageMultiplier(AgeStage stage) {
        return switch (stage) {
            case CHILD -> 0.6f;
            case ADOLESCENT -> 0.8f;
            case ADULT -> 1.0f;
            case MASTER -> 1.0f;
        };
    }

    public static AgeStage fromAge(int age) {
        for (AgeStage stage : values()) {
            if (age >= stage.min && age <= stage.max) {
                return stage;
            }
        }
        return ADULT;
    }
}
