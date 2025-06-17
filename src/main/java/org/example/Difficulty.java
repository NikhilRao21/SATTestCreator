package org.example;

public enum Difficulty {
    EASY,
    MEDIUM,
    HARD;

    public static Difficulty parse(String str) {
        return Difficulty.valueOf(str.toUpperCase().replace(" ", "_").replace(",", ""));
    }
}
