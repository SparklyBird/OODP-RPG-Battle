package com.sparklybird.oodp.characters.heroes;

import com.sparklybird.oodp.characters.Character;

public abstract class Hero extends Character {
    public Hero(String name, String emoji, int hp, int armorClass,
                int attackBonus, int damageDie, int damageBonus) {
        super(name, emoji, hp, armorClass, attackBonus, damageDie, damageBonus);
    }
}