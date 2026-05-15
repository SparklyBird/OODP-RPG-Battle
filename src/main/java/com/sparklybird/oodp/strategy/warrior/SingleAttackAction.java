package com.sparklybird.oodp.strategy.warrior;

import com.sparklybird.oodp.characters.Character;
import com.sparklybird.oodp.strategy.ActionStrategy;
import java.util.List;
import java.util.Random;

public class SingleAttackAction implements ActionStrategy {
    private final Random random = new Random();
    @Override
    public void execute(Character actor, List<Character> allies, List<Character> enemies) {
        List<Character> aliveEnemies = enemies.stream()
                .filter(Character::isAlive)
                .toList();
        if (aliveEnemies.isEmpty()) return;
        Character target = aliveEnemies.get(random.nextInt(aliveEnemies.size()));
        rollAttack(actor, target);
    }
    private void rollAttack(Character attacker, Character target) {
        int d20 = random.nextInt(20) + 1;
        System.out.println("   " + attacker.getEmoji() + " " + attacker.getName()
                + " attacks " + target.getName());
        if (d20 == 1) {
            System.out.println("   🎲 d20: 1 → CRITICAL MISS!");
            return;
        }
        boolean crit = d20 == 20;
        int total = d20 + attacker.getAttackBonus();
        if (!crit && total < target.getArmorClass()) {
            System.out.println("   🎲 d20: " + d20 + " (+" + attacker.getAttackBonus()
                    + " = " + total + ") vs AC " + target.getArmorClass() + " → MISS");
            return;
        }
        int damage = random.nextInt(attacker.getDamageDie()) + 1 + attacker.getDamageBonus();
        if (crit) damage *= 2;
        int hpBefore = target.getHp();
        target.takeDamage(damage);
        int hpAfter = target.getHp();
        System.out.println("   🎲 d20: " + d20
                + (crit ? " 💥 CRIT!" : " (+" + attacker.getAttackBonus() + " = " + total + ")")
                + " → ⚔️ Damage: " + damage);
        System.out.println("   ❤️ " + target.getName() + " HP: " + hpBefore + " → " + hpAfter);
    }

    @Override
    public String getName() { return "Single Attack"; }
}