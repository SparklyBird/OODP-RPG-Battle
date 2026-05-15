package com.sparklybird.oodp.state;

import com.sparklybird.oodp.characters.Character;

public class StunnedState implements CharacterState {
    private int turnsRemaining = 1;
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
        return false; // skip turn
    }

    @Override
    public void onTurnStart(Character character) {
        System.out.println("   💫 " + character.getName() + " is stunned, skipping turn");
        turnsRemaining--;
        if (turnsRemaining <= 0) {
            character.setState(new NormalState());
        }
    }

    @Override
    public String getName() {
        return "Stunned";
    }
}