package com.sparklybird.oodp.state;

import com.sparklybird.oodp.characters.Character;

public interface CharacterState {
    int modifyAttackRoll(int roll);
    int modifyDamage(int damage);
    boolean canAct();
    void onTurnStart(Character character);
    String getName();
}