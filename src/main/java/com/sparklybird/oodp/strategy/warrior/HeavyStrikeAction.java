package com.sparklybird.oodp.strategy.warrior;

import com.sparklybird.oodp.characters.Character;
import com.sparklybird.oodp.strategy.ActionStrategy;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class HeavyStrikeAction implements ActionStrategy {
    private final Random random = new Random();
    @Override
    public void execute(Character actor, List<Character> allies, List<Character> enemies) {
        Character target = enemies.stream()
                .filter(Character::isAlive)
                .max(Comparator.comparingInt(Character::getHp))
                .orElse(null);
        if (target == null) return;
        actor.setCooldown(getName(), getCooldown());
        actor.spendActionPoints(getActionPointCost());
        System.out.println("   " + actor.getEmoji() + " " + actor.getName()
                + " unleashes Heavy Strike on " + target.getName() + "! [-" + getActionPointCost() + " AP]");
        int d20 = random.nextInt(20) + 1;
        if (d20 == 1) {
            System.out.println("   🎲 d20: 1 → CRITICAL MISS!");
            return;
        }
        boolean crit = d20 == 20;
        int total = d20 + actor.getAttackBonus();
        if (!crit && total < target.getArmorClass()) {
            System.out.println("   🎲 d20: " + d20 + " → MISS");
            return;
        }
        int damage = (random.nextInt(10) + 1) + (random.nextInt(10) + 1) + actor.getDamageBonus();
        if (crit) damage *= 2;
        int hpBefore = target.getHp();
        target.takeDamage(damage);
        int hpAfter = target.getHp();
        System.out.println("   💥 Damage: " + damage + (crit ? " 💥 CRIT!" : ""));
        System.out.println("   ❤️ " + target.getName() + " HP: " + hpBefore + " → " + hpAfter);
    }

    @Override
    public String getName() { return "Heavy Strike"; }

    @Override
    public int getCooldown() { return 2; }

    @Override
    public int getActionPointCost() { return 4; }
}