package com.sparklybird.oodp.strategy.warrior;

import com.sparklybird.oodp.characters.Character;
import com.sparklybird.oodp.strategy.ActionStrategy;
import java.util.List;
import java.util.Random;

public class CleaveAction implements ActionStrategy {
    private final Random random = new Random();
    @Override
    public void execute(Character actor, List<Character> allies, List<Character> enemies) {
        actor.setCooldown(getName(), getCooldown());
        actor.spendActionPoints(getActionPointCost());
        System.out.println("   " + actor.getEmoji() + " " + actor.getName()
                + " cleaves all enemies! [-" + getActionPointCost() + " AP]");
        for (Character target : enemies) {
            if (!target.isAlive()) continue;
            int damage = random.nextInt(4) + 1 + 1;
            int hpBefore = target.getHp();
            target.takeDamage(damage);
            System.out.println("   ⚔️ " + target.getName() + " takes " + damage
                    + " dmg (HP: " + hpBefore + " → " + target.getHp() + ")");
        }
    }

    @Override
    public String getName() { return "Cleave"; }

    @Override
    public int getCooldown() { return 2; }

    @Override
    public int getActionPointCost() { return 3; }
}