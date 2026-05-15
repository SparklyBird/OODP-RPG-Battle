package com.sparklybird.oodp.strategy.mage;

import com.sparklybird.oodp.characters.Character;
import com.sparklybird.oodp.strategy.ActionStrategy;
import java.util.List;
import java.util.Random;

public class StaffAttack implements ActionStrategy {
    private final Random random = new Random();
    @Override
    public void execute(Character actor, List<Character> allies, List<Character> enemies) {
        List<Character> aliveEnemies = enemies.stream()
                .filter(Character::isAlive)
                .toList();
        if (aliveEnemies.isEmpty()) return;
        Character target = aliveEnemies.get(random.nextInt(aliveEnemies.size()));
        int d20 = random.nextInt(20) + 1;
        actor.restoreMana(8);
        System.out.println("   " + actor.getEmoji() + " " + actor.getName()
                + " strikes " + target.getName() + " with staff. [+8 mana]");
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
        int damage = random.nextInt(4) + 1 + 2; // 1d4+2, weak
        if (crit) damage *= 2;
        int hpBefore = target.getHp();
        target.takeDamage(damage);
        System.out.println("   🎲 d20: " + d20 + " → 🪄 Damage: " + damage
                + (crit ? " 💥 CRIT!" : ""));
        System.out.println("   ❤️ " + target.getName() + " HP: " + hpBefore + " → " + target.getHp());
    }

    @Override
    public String getName() { return "Staff Attack"; }
}