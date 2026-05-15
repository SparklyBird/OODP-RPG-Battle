package com.sparklybird.oodp.characters.factory;

import com.sparklybird.oodp.characters.Character;
import com.sparklybird.oodp.characters.heroes.Mage;
import com.sparklybird.oodp.characters.heroes.Tank;
import com.sparklybird.oodp.characters.heroes.Warrior;

public class HeroFactory extends CharacterFactory {
    @Override
    public Character create(String type) {
        return switch (type.toLowerCase()) {
            case "tank" -> new Tank();
            case "warrior" -> new Warrior();
            case "mage" -> new Mage();
            default -> throw new IllegalArgumentException("Unknown hero type: " + type);
        };
    }
}