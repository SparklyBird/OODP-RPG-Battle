package com.sparklybird.oodp;

import com.sparklybird.oodp.characters.Character;
import com.sparklybird.oodp.characters.heroes.Mage;
import com.sparklybird.oodp.characters.heroes.Tank;
import com.sparklybird.oodp.characters.heroes.Warrior;
import com.sparklybird.oodp.group.CharacterGroup;
import com.sparklybird.oodp.observer.BattleEvent;
import com.sparklybird.oodp.observer.BattleObserver;
import com.sparklybird.oodp.observer.BattleSubject;
import com.sparklybird.oodp.state.BerserkState;
import com.sparklybird.oodp.state.PoisonedState;
import com.sparklybird.oodp.state.StunnedState;
import com.sparklybird.oodp.strategy.ActionStrategy;
import com.sparklybird.oodp.strategy.mage.FireballAction;
import com.sparklybird.oodp.strategy.mage.HealAction;
import com.sparklybird.oodp.strategy.mage.StaffAttack;
import com.sparklybird.oodp.strategy.mage.ThunderstormAction;
import com.sparklybird.oodp.strategy.monster.DragonBreathAction;
import com.sparklybird.oodp.strategy.tank.AggroAction;
import com.sparklybird.oodp.strategy.tank.BoostAllyAction;
import com.sparklybird.oodp.strategy.tank.DefendAction;
import com.sparklybird.oodp.strategy.tank.TankAttack;
import com.sparklybird.oodp.strategy.warrior.CleaveAction;
import com.sparklybird.oodp.strategy.warrior.HeavyStrikeAction;
import com.sparklybird.oodp.strategy.warrior.SingleAttackAction;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BattleEngine implements BattleSubject {
    private final CharacterGroup party;
    private final CharacterGroup enemies;
    private final List<BattleObserver> observers = new ArrayList<>();
    private final Random random = new Random();
    private int turnNumber = 0;
    public BattleEngine(CharacterGroup party, CharacterGroup enemies) {
        this.party = party;
        this.enemies = enemies;
    }

    @Override
    public void addObserver(BattleObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(BattleObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(BattleEvent event) {
        for (BattleObserver o : observers) {
            o.onEvent(event);
        }
    }

    public void start() {
        renderBattlefield();
        while (party.isAlive() && enemies.isAlive()) {
            turnNumber++;
            notifyObservers(new BattleEvent(BattleEvent.Type.TURN_START, "Turn " + turnNumber));
            heroesTurn();
            if (!enemies.isAlive()) break;
            enemiesTurn();
            if (!party.isAlive()) break;
            renderBattlefield();
        }
        announceWinner();
    }

    private void heroesTurn() {
        for (Character hero : party.getAliveMembers()) {
            hero.tickCooldowns();
            hero.clearTempArmorBonus();
            hero.restoreActionPoints(2);
        }
        for (Character hero : party.getAliveMembers()) {
            hero.onTurnStart();
            if (!hero.isAlive()) continue;
            if (!hero.getState().canAct()) {
                System.out.println("   💫 " + hero.getName() + " can't act this turn");
                continue;
            }
            ActionStrategy action = pickHeroAction(hero);
            action.execute(hero, party.getMembers(), enemies.getMembers());
            applyRandomStatusEffect(hero, enemies.getAliveMembers());
        }
    }

    private void enemiesTurn() {
        for (Character enemy : enemies.getAliveMembers()) {
            enemy.tickCooldowns();
            enemy.clearTempArmorBonus();
        }
        for (Character enemy : enemies.getAliveMembers()) {
            enemy.onTurnStart();
            if (!enemy.isAlive()) continue;
            if (!enemy.getState().canAct()) {
                System.out.println("   💫 " + enemy.getName() + " can't act this turn");
                continue;
            }
            ActionStrategy action = pickEnemyAction(enemy);
            action.execute(enemy, enemies.getMembers(), party.getMembers());
        }
    }

    private ActionStrategy pickEnemyAction(Character enemy) {
        String name = enemy.getName();
        if (name.contains("Dragon")) {
            DragonBreathAction breath = new DragonBreathAction();
            if (breath.canExecute(enemy) && random.nextInt(100) < 40) {
                return breath;
            }
            return new SingleAttackAction();
        }
        return new SingleAttackAction();
    }

    private ActionStrategy pickHeroAction(Character hero) {
        String name = hero.getName();
        if (hero instanceof Tank || name.contains("Tank")) {
            return pickTankAction(hero);
        }
        if (hero instanceof Warrior || name.contains("Warrior")) {
            return pickWarriorAction(hero);
        }
        if (hero instanceof Mage || name.contains("Mage")) {
            return pickMageAction(hero);
        }
        return new SingleAttackAction();
    }

    private ActionStrategy pickTankAction(Character tank) {
        ActionStrategy defend = new DefendAction();
        ActionStrategy boost = new BoostAllyAction();
        ActionStrategy aggro = new AggroAction();
        ActionStrategy attack = new TankAttack();
        long aliveAlliesOther = party.getAliveMembers().stream()
                .filter(a -> a != tank).count();
        long aliveEnemyCount = enemies.getAliveMembers().size();
        double selfHpPercent = (double) tank.getHp() / tank.getMaxHp();
        if (selfHpPercent < 0.3 && defend.canExecute(tank)) {
            return defend;
        }
        if (aliveAlliesOther > 0) {
            Character lowAlly = party.getAliveMembers().stream()
                    .filter(a -> a != tank)
                    .filter(a -> (double) a.getHp() / a.getMaxHp() < 0.4)
                    .findFirst()
                    .orElse(null);
            if (lowAlly != null && boost.canExecute(tank)) {
                return boost;
            }
        }
        if (aliveAlliesOther == 0) {
            return attack;
        }
        if (aliveEnemyCount >= 2 && aggro.canExecute(tank)) {
            return aggro;
        }
        if (defend.canExecute(tank)) return defend;
        if (boost.canExecute(tank)) return boost;
        if (aggro.canExecute(tank)) return aggro;
        return attack;
    }

    private ActionStrategy pickWarriorAction(Character warrior) {
        ActionStrategy cleave = new CleaveAction();
        ActionStrategy heavy = new HeavyStrikeAction();
        ActionStrategy single = new SingleAttackAction();
        long aliveEnemyCount = enemies.getAliveMembers().size();
        if (aliveEnemyCount >= 2 && cleave.canExecute(warrior)) {
            return cleave;
        }
        Character highHpEnemy = enemies.getAliveMembers().stream()
                .filter(e -> e.getHp() > 50)
                .findFirst()
                .orElse(null);
        if (highHpEnemy != null && heavy.canExecute(warrior)) {
            return heavy;
        }
        if (heavy.canExecute(warrior)) return heavy;
        if (cleave.canExecute(warrior)) return cleave;
        return single;
    }

    private ActionStrategy pickMageAction(Character mage) {
        ActionStrategy heal = new HealAction();
        ActionStrategy fireball = new FireballAction();
        ActionStrategy thunder = new ThunderstormAction();
        ActionStrategy staff = new StaffAttack();
        Character hurtAlly = party.getAliveMembers().stream()
                .filter(a -> a != mage)
                .filter(a -> (double) a.getHp() / a.getMaxHp() < 0.5)
                .min((a, b) -> Integer.compare(a.getHp(), b.getHp()))
                .orElse(null);
        if (hurtAlly != null && heal.canExecute(mage)) {
            return heal;
        }
        long aliveEnemyCount = enemies.getAliveMembers().size();
        if (aliveEnemyCount >= 2 && thunder.canExecute(mage)) {
            return thunder;
        }
        if (fireball.canExecute(mage)) {
            return fireball;
        }
        return staff;
    }

    private void applyRandomStatusEffect(Character attacker, List<Character> targets) {
        if (random.nextInt(100) >= 15) return;
        if (targets.isEmpty()) return;
        Character target = targets.get(random.nextInt(targets.size()));
        int roll = random.nextInt(3);
        switch (roll) {
            case 0 -> target.setState(new PoisonedState());
            case 1 -> target.setState(new BerserkState());
            default -> target.setState(new StunnedState());
        }
    }

    private void renderBattlefield() {
        System.out.println();
        System.out.println("═══════════════════════════════════════════");
        System.out.println("                BATTLEFIELD");
        System.out.println("═══════════════════════════════════════════");
        printRow(enemies.getMembers());
        System.out.println();
        printRow(party.getMembers());
        System.out.println("═══════════════════════════════════════════");
    }

    private void printRow(List<Character> chars) {
        StringBuilder row1 = new StringBuilder("   ");
        StringBuilder row2 = new StringBuilder("   ");
        StringBuilder row3 = new StringBuilder("   ");
        StringBuilder row4 = new StringBuilder("   ");
        boolean anyMana = false;
        boolean anyAp = false;
        int columnWidth = 20;
        for (Character c : chars) {
            boolean isBoss = c.getName().contains("Dragon");
            String prefix = isBoss ? "👑 " : "   ";
            String displayName = prefix + c.getEmoji() + " " + c.getName();
            String hp = "   HP:" + String.format("%3d", c.getHp()) + "/" + String.format("%-3d", c.getMaxHp());
            String mp = c.getMaxMana() > 0
                    ? "   MP:" + String.format("%3d", c.getMana()) + "/" + String.format("%-3d", c.getMaxMana())
                    : "";
            String ap = c.getMaxActionPoints() > 0
                    ? "   AP:" + String.format("%2d", c.getActionPoints()) + "/" + String.format("%-2d", c.getMaxActionPoints())
                    : "";
            row1.append(padVisual(displayName, columnWidth));
            row2.append(padVisual(hp, columnWidth));
            row3.append(padVisual(mp, columnWidth));
            row4.append(padVisual(ap, columnWidth));
            if (c.getMaxMana() > 0) anyMana = true;
            if (c.getMaxActionPoints() > 0) anyAp = true;
        }
        System.out.println(row1);
        System.out.println(row2);
        if (anyMana) System.out.println(row3);
        if (anyAp) System.out.println(row4);
    }

    private String padVisual(String text, int targetWidth) {
        int currentWidth = visualWidth(text);
        StringBuilder sb = new StringBuilder(text);
        while (currentWidth < targetWidth) {
            sb.append(' ');
            currentWidth++;
        }
        return sb.toString();
    }

    private int visualWidth(String s) {
        int width = 0;
        int i = 0;
        while (i < s.length()) {
            int cp = s.codePointAt(i);
            if (cp == 0xFE0F || cp == 0x200D) {
                // variation selector & ZWJ: 0 width
            } else if (isEmoji(cp)) {
                width += 2;
            } else {
                width += 1;
            }
            i += java.lang.Character.charCount(cp);
        }
        return width;
    }

    private boolean isEmoji(int cp) {
        return (cp >= 0x1F000 && cp <= 0x1FFFF)
                || (cp >= 0x2600 && cp <= 0x27BF)
                || (cp >= 0x2300 && cp <= 0x23FF)
                || (cp >= 0x2B00 && cp <= 0x2BFF);
    }

    private void announceWinner() {
        if (party.isAlive()) {
            notifyObservers(new BattleEvent(BattleEvent.Type.BATTLE_END, "🏆 HEROES VICTORIOUS 🏆"));
        } else {
            notifyObservers(new BattleEvent(BattleEvent.Type.BATTLE_END, "💀 MONSTERS WIN 💀"));
        }
        System.out.println();
        System.out.println("Final HP totals:");
        System.out.println("  Heroes:   " + party.getTotalHp());
        System.out.println("  Monsters: " + enemies.getTotalHp());
        System.out.println("  Turns:    " + turnNumber);
    }
}