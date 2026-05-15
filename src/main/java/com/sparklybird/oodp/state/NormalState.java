package com.sparklybird.oodp.state;

import com.sparklybird.oodp.characters.Character;

public class NormalState implements CharacterState {
    @Override
    public int modifyAttackRoll(int roll) {
        return roll;
    }

    @Override
    public int modifyDamage(int damage) {
        return damage;
    }

    @Override
    public boolean canAct() {
        return true;
    }

    @Override
    public void onTurnStart(Character character) {
        // nothing
    }

    @Override
    public String getName() {
        return "Normal";
    }
}