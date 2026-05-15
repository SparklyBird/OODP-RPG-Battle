package com.sparklybird.oodp.strategy.monster;

import com.sparklybird.oodp.characters.Character;
import com.sparklybird.oodp.strategy.ActionStrategy;
import java.util.List;
import java.util.Random;

public class DragonBreathAction implements ActionStrategy {

    private final Random random = new Random();

    @Override
    public void execute(Character actor, List<Character> allies, List<Character> enemies) {
        actor.setCooldown(getName(), getCooldown());

        System.out.println("   " + actor.getEmoji() + " " + actor.getName()
                + " breathes fire on all heroes!");

        int d20 = random.nextInt(20) + 1;
        boolean crit = d20 == 20;
        System.out.println("   🎲 d20: " + d20 + (crit ? " 💥 CRIT!" : ""));

        for (Character target : enemies) {
            if (!target.isAlive()) continue;
            int damage = (random.nextInt(8) + 1) + actor.getDamageBonus(); // was 2d8, now 1d8
            if (crit) damage *= 2;
            int hpBefore = target.getHp();
            target.takeDamage(damage);
            System.out.println("   🔥 " + target.getName() + " takes " + damage
                    + " (HP: " + hpBefore + " → " + target.getHp() + ")");
        }
    }

    @Override
    public String getName() { return "Dragon Breath"; }

    @Override
    public int getCooldown() { return 4; } // was 3
}