package com.sparklybird.oodp.strategy;

import com.sparklybird.oodp.characters.Character;
import java.util.List;

public interface ActionStrategy {
    void execute(Character actor, List<Character> allies, List<Character> enemies);
    String getName();
    default int getManaCost() { return 0; }
    default int getActionPointCost() { return 0; }
    default int getCooldown() { return 0; }
    default boolean canExecute(Character actor) {
        return actor.getMana() >= getManaCost()
                && actor.getActionPoints() >= getActionPointCost()
                && !actor.isOnCooldown(getName());
    }
}