package com.sparklybird.oodp.equipment;

import com.sparklybird.oodp.characters.Character;

public class Weapon extends EquippedCharacter {
    private static final int ATTACK_BONUS = 2;
    private static final int DAMAGE_BONUS = 2;
    public Weapon(Character wrapped) {
        super(wrapped);
        this.attackBonus = wrapped.getAttackBonus() + ATTACK_BONUS;
        this.damageBonus = wrapped.getDamageBonus() + DAMAGE_BONUS;
    }
}