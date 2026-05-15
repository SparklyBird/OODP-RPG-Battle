package com.sparklybird.oodp.characters.monsters;

import com.sparklybird.oodp.characters.Character;

public abstract class Monster extends Character {
    public Monster(String name, String emoji, int hp, int armorClass,
                   int attackBonus, int damageDie, int damageBonus) {
        super(name, emoji, hp, armorClass, attackBonus, damageDie, damageBonus);
    }
}