package com.sparklybird.oodp.strategy.mage;

import com.sparklybird.oodp.characters.Character;
import com.sparklybird.oodp.strategy.ActionStrategy;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class HealAction implements ActionStrategy {
    private final Random random = new Random();
    @Override
    public void execute(Character actor, List<Character> allies, List<Character> enemies) {
        Character target = allies.stream()
                .filter(Character::isAlive)
                .filter(a -> a != actor)
                .min(Comparator.comparingInt(Character::getHp))
                .orElse(actor);
        actor.spendMana(getManaCost());
        actor.setCooldown(getName(), getCooldown());
        int heal = (random.nextInt(6) + 1) + (random.nextInt(6) + 1) + 4;
        int before = target.getHp();
        target.heal(heal);
        int after = target.getHp();
        System.out.println("   " + actor.getEmoji() + " " + actor.getName()
                + " heals " + target.getName() + "! [-" + getManaCost() + " mana]");
        System.out.println("   💖 Heal: " + heal + " (HP: " + before + " → " + after + ")");
    }

    @Override
    public String getName() { return "Heal"; }

    @Override
    public int getManaCost() { return 20; }

    @Override
    public int getCooldown() { return 2; }
}