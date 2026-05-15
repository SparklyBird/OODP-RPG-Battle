package com.sparklybird.oodp.strategy.tank;

import com.sparklybird.oodp.characters.Character;
import com.sparklybird.oodp.strategy.ActionStrategy;
import java.util.List;

public class AggroAction implements ActionStrategy {
    @Override
    public void execute(Character actor, List<Character> allies, List<Character> enemies) {
        actor.setCooldown(getName(), getCooldown());
        actor.spendActionPoints(getActionPointCost());
        System.out.println("   " + actor.getEmoji() + " " + actor.getName()
                + " roars and taunts all enemies! [-" + getActionPointCost() + " AP]");
        System.out.println("   👹 Enemies will focus on " + actor.getName() + " next turn.");
    }

    @Override
    public String getName() { return "Aggro"; }

    @Override
    public int getCooldown() { return 2; }

    @Override
    public int getActionPointCost() { return 2; }
}