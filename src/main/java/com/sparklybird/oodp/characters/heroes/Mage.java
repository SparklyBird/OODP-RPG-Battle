package com.sparklybird.oodp.characters.heroes;

public class Mage extends Hero {
    public Mage() {
        super(
                "Mage",
                "✨",
                65,
                11,
                5,
                10,
                4
        );
        this.mana = 100;
        this.maxMana = 100;
    }
}