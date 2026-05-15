package com.sparklybird.oodp.strategy.tank;

import com.sparklybird.oodp.characters.Character;
import com.sparklybird.oodp.strategy.ActionStrategy;
import java.util.List;

public class DefendAction implements ActionStrategy {
    @Override
    public void execute(Character actor, List<Character> allies, List<Character> enemies) {
        actor.setCooldown(getName(), getCooldown());
        actor.spendActionPoints(getActionPointCost());
        int boost = 5;
        actor.addTempArmorBonus(boost);
        System.out.println("   " + actor.getEmoji() + " " + actor.getName()
                + " braces for impact! AC +" + boost
                + " (now " + actor.getArmorClass() + ") [-" + getActionPointCost() + " AP]");
    }

    @Override
    public String getName() { return "Defend"; }

    @Override
    public int getCooldown() { return 1; }

    @Override
    public int getActionPointCost() { return 2; }
}