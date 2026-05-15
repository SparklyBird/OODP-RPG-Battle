package com.sparklybird.oodp.characters.factory;

import com.sparklybird.oodp.characters.Character;
import com.sparklybird.oodp.characters.monsters.Dragon;
import com.sparklybird.oodp.characters.monsters.Ghost;
import com.sparklybird.oodp.characters.monsters.Goblin;

public class MonsterFactory extends CharacterFactory {
    @Override
    public Character create(String type) {
        return switch (type.toLowerCase()) {
            case "goblin" -> new Goblin();
            case "ghost" -> new Ghost();
            case "dragon" -> new Dragon();
            default -> throw new IllegalArgumentException("Unknown monster type: " + type);
        };
    }
}