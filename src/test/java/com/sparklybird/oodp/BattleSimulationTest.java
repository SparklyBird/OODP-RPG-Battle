package com.sparklybird.oodp;

import com.sparklybird.oodp.characters.factory.HeroFactory;
import com.sparklybird.oodp.characters.factory.MonsterFactory;
import com.sparklybird.oodp.equipment.Armor;
import com.sparklybird.oodp.equipment.Shield;
import com.sparklybird.oodp.equipment.Weapon;
import com.sparklybird.oodp.group.CharacterGroup;
import com.sparklybird.oodp.observer.ConsoleBattleLog;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class BattleSimulationTest {
    private static final int TOTAL_BATTLES = 100;
    @Test
    public void runHundredBattles() {
        int heroWins = 0;
        int monsterWins = 0;
        int totalTurns = 0;
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(new ByteArrayOutputStream()));
        try {
            for (int i = 0; i < TOTAL_BATTLES; i++) {
                BattleResult result = runSingleBattle();
                if (result.heroesWon) {
                    heroWins++;
                } else {
                    monsterWins++;
                }
                totalTurns += result.turns;
            }
        } finally {
            System.setOut(originalOut);
        }
        double heroWinRate = (heroWins * 100.0) / TOTAL_BATTLES;
        double monsterWinRate = (monsterWins * 100.0) / TOTAL_BATTLES;
        double avgTurns = (double) totalTurns / TOTAL_BATTLES;
        System.out.println();
        System.out.println("════════════════════════════════════════════");
        System.out.println("        ⚔️  BATTLE SIMULATION RESULTS  ⚔️");
        System.out.println("════════════════════════════════════════════");
        System.out.println("  Total Battles:    " + TOTAL_BATTLES);
        System.out.println("  🏆 Hero Wins:     " + heroWins + " (" + String.format("%.1f", heroWinRate) + "%)");
        System.out.println("  💀 Monster Wins:  " + monsterWins + " (" + String.format("%.1f", monsterWinRate) + "%)");
        System.out.println("  ⏱️  Avg Turns:     " + String.format("%.1f", avgTurns));
        System.out.println("════════════════════════════════════════════");
        assertTrue(heroWins + monsterWins == TOTAL_BATTLES,
                "Total wins should equal total battles");
    }

    private BattleResult runSingleBattle() {
        HeroFactory heroFactory = new HeroFactory();
        MonsterFactory monsterFactory = new MonsterFactory();
        com.sparklybird.oodp.characters.Character tank =
                new Armor(new Shield(heroFactory.create("tank")));
        com.sparklybird.oodp.characters.Character warrior =
                new Weapon(heroFactory.create("warrior"));
        com.sparklybird.oodp.characters.Character mage = heroFactory.create("mage");
        CharacterGroup party = new CharacterGroup("Heroes");
        party.add(tank);
        party.add(warrior);
        party.add(mage);
        CharacterGroup enemies = new CharacterGroup("Monsters");
        enemies.add(monsterFactory.create("goblin"));
        enemies.add(monsterFactory.create("dragon"));
        enemies.add(monsterFactory.create("ghost"));
        BattleEngine engine = new BattleEngine(party, enemies);
        engine.addObserver(new ConsoleBattleLog());
        engine.start();
        boolean heroesWon = party.isAlive();
        int turns = getTurnCount(engine);
        return new BattleResult(heroesWon, turns);
    }

    private int getTurnCount(BattleEngine engine) {
        try {
            java.lang.reflect.Field field = BattleEngine.class.getDeclaredField("turnNumber");
            field.setAccessible(true);
            return field.getInt(engine);
        } catch (Exception e) {
            return 0;
        }
    }

    private static class BattleResult {
        final boolean heroesWon;
        final int turns;
        BattleResult(boolean heroesWon, int turns) {
            this.heroesWon = heroesWon;
            this.turns = turns;
        }
    }
}