package com.sparklybird.oodp.equipment;

import com.sparklybird.oodp.characters.Character;

public class Shield extends EquippedCharacter {
    private static final int AC_BONUS = 2;
    public Shield(Character wrapped) {
        super(wrapped);
        this.armorClass = wrapped.getArmorClass() + AC_BONUS;
    }
}