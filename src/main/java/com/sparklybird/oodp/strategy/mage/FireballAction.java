package com.sparklybird.oodp.strategy.mage;

import com.sparklybird.oodp.characters.Character;
import com.sparklybird.oodp.strategy.ActionStrategy;
import java.util.List;
import java.util.Random;

public class FireballAction implements ActionStrategy {
    private final Random random = new Random();
    @Override
    public void execute(Character actor, List<Character> allies, List<Character> enemies) {
        List<Character> aliveEnemies = enemies.stream()
                .filter(Character::isAlive)
                .toList();
        if (aliveEnemies.isEmpty()) return;
        actor.spendMana(getManaCost());
        actor.setCooldown(getName(), getCooldown());
        Character target = aliveEnemies.get(random.nextInt(aliveEnemies.size()));
        int d20 = random.nextInt(20) + 1;
        System.out.println("   " + actor.getEmoji() + " " + actor.getName()
                + " hurls a Fireball at " + target.getName() + "! [-" + getManaCost() + " mana]");
        if (d20 == 1) {
            System.out.println("   🎲 d20: 1 → CRITICAL MISS! Spell fizzles.");
            return;
        }
        boolean crit = d20 == 20;
        int total = d20 + actor.getAttackBonus();
        if (!crit && total < target.getArmorClass()) {
            System.out.println("   🎲 d20: " + d20 + " → MISS");
            return;
        }
        int damage = random.nextInt(10) + 1 + actor.getDamageBonus();
        if (crit) damage *= 2;
        int hpBefore = target.getHp();
        target.takeDamage(damage);
        int hpAfter = target.getHp();
        System.out.println("   🔥 Damage: " + damage + (crit ? " 💥 CRIT!" : ""));
        System.out.println("   ❤️ " + target.getName() + " HP: " + hpBefore + " → " + hpAfter);
    }

    @Override
    public String getName() { return "Fireball"; }

    @Override
    public int getManaCost() { return 15; }

    @Override
    public int getCooldown() { return 1; }
}