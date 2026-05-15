package com.sparklybird.oodp.state;

import com.sparklybird.oodp.characters.Character;

public class BerserkState implements CharacterState {
    private int turnsRemaining = 2;
    @Override
    public int modifyAttackRoll(int roll) {
        return roll;
    }

    @Override
    public int modifyDamage(int damage) {
        return (int) (damage * 1.5); // +50% damage
    }

    @Override
    public boolean canAct() {
        return true;
    }

    @Override
    public void onTurnStart(Character character) {
        turnsRemaining--;
        if (turnsRemaining <= 0) {
            character.setState(new NormalState());
        }
    }

    @Override
    public String getName() {
        return "Berserk";
    }
}