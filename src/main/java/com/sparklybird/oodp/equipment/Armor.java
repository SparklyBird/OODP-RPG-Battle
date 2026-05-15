package com.sparklybird.oodp.equipment;

import com.sparklybird.oodp.characters.Character;

public class Armor extends EquippedCharacter {

    private static final int AC_BONUS = 3;
    private static final int HP_BONUS = 20;

    public Armor(Character wrapped) {
        super(wrapped);
        this.armorClass = wrapped.getArmorClass() + AC_BONUS;
        this.maxHp = wrapped.getMaxHp() + HP_BONUS;
        this.hp = wrapped.getHp() + HP_BONUS;
    }
}