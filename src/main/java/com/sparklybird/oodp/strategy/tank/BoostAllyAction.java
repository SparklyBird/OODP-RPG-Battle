package com.sparklybird.oodp.strategy.tank;

import com.sparklybird.oodp.characters.Character;
import com.sparklybird.oodp.strategy.ActionStrategy;
import java.util.List;
import java.util.Random;

public class BoostAllyAction implements ActionStrategy {
    private final Random random = new Random();
    @Override
    public void execute(Character actor, List<Character> allies, List<Character> enemies) {
        List<Character> otherAllies = allies.stream()
                .filter(a -> a != actor && a.isAlive())
                .toList();

        if (otherAllies.isEmpty()) {
            System.out.println("   " + actor.getEmoji() + " " + actor.getName()
                    + " has no allies to boost.");
            return;
        }
        actor.setCooldown(getName(), getCooldown());
        actor.spendActionPoints(getActionPointCost());
        Character target = otherAllies.get(random.nextInt(otherAllies.size()));
        int boost = 4;
        target.addTempArmorBonus(boost);
        System.out.println("   " + actor.getEmoji() + " " + actor.getName()
                + " shields " + target.getName() + "! AC +" + boost
                + " (now " + target.getArmorClass() + ") [-" + getActionPointCost() + " AP]");
    }

    @Override
    public String getName() { return "Boost Ally"; }

    @Override
    public int getCooldown() { return 2; }

    @Override
    public int getActionPointCost() { return 3; }
}