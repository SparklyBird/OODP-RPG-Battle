package com.sparklybird.oodp.equipment;

import com.sparklybird.oodp.characters.Character;

public abstract class EquippedCharacter extends Character {

    protected final Character wrapped;

    public EquippedCharacter(Character wrapped) {
        super(
                wrapped.getName(),
                wrapped.getEmoji(),
                wrapped.getMaxHp(),
                wrapped.getArmorClass(),
                wrapped.getAttackBonus(),
                wrapped.getDamageDie(),
                wrapped.getDamageBonus()
        );
        this.wrapped = wrapped;
        this.hp = wrapped.getHp();
    }

    @Override
    public void takeDamage(int damage) {
        wrapped.takeDamage(damage);
        this.hp = wrapped.getHp();
    }

    @Override
    public void heal(int amount) {
        wrapped.heal(amount);
        this.hp = wrapped.getHp();
    }
}