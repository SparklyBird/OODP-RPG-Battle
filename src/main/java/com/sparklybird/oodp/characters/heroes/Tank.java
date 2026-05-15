package com.sparklybird.oodp.characters.heroes;

public class Tank extends Hero {
    public Tank() {
        super(
                "Tank",
                "🛡️",
                120,
                16,
                4,
                6,
                2
        );
        this.actionPoints = 5;
        this.maxActionPoints = 5;
    }
}