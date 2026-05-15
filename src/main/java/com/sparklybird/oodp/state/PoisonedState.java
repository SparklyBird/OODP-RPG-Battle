package com.sparklybird.oodp.state;

import com.sparklybird.oodp.characters.Character;

public class PoisonedState implements CharacterState {
    private int turnsRemaining = 3;
    @Override
    public int modifyAttackRoll(int roll) {
        return roll - 2; // -2 to hit while poisoned
    }

    @Override
    public int modifyDamage(int damage) {
        return (int) (damage * 0.7); // -30% damage
    }

    @Override
    public boolean canAct() {
        return true;
    }

    @Override
    public void onTurnStart(Character character) {
        int poisonDamage = 3;
        character.takeDamage(poisonDamage);
        System.out.println("   🧪 " + character.getName()
                + " takes " + poisonDamage + " poison damage");

        turnsRemaining--;
        if (turnsRemaining <= 0) {
            character.setState(new NormalState());
        }
    }

    @Override
    public String getName() {
        return "Poisoned";
    }
}