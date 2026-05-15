package com.sparklybird.oodp.characters.heroes;

public class Warrior extends Hero {
    public Warrior() {
        super(
                "Warrior",
                "⚔️",
                90,
                14,
                6,
                8,
                3
        );
        this.actionPoints = 5;
        this.maxActionPoints = 5;
    }
}