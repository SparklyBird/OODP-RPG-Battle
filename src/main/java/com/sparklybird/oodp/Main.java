package com.sparklybird.oodp;

import com.sparklybird.oodp.characters.Character;
import com.sparklybird.oodp.characters.factory.HeroFactory;
import com.sparklybird.oodp.characters.factory.MonsterFactory;
import com.sparklybird.oodp.equipment.Armor;
import com.sparklybird.oodp.equipment.Shield;
import com.sparklybird.oodp.equipment.Weapon;
import com.sparklybird.oodp.group.CharacterGroup;
import com.sparklybird.oodp.observer.ConsoleBattleLog;

public class Main {
    public static void main(String[] args) {
        System.out.println("⚔️  OODP RPG BATTLE SIMULATOR  ⚔️");
        System.out.println();

        HeroFactory heroFactory = new HeroFactory();
        MonsterFactory monsterFactory = new MonsterFactory();

        // Build heroes — wrap some with equipment (Decorator)
        Character tank = new Shield(new Armor(heroFactory.create("tank")));
        Character warrior = new Weapon(heroFactory.create("warrior"));
        Character mage = heroFactory.create("mage");

        CharacterGroup party = new CharacterGroup("Heroes");
        party.add(tank);
        party.add(warrior);
        party.add(mage);

        // Build enemies
        CharacterGroup enemies = new CharacterGroup("Monsters");
        enemies.add(monsterFactory.create("goblin"));
        enemies.add(monsterFactory.create("dragon"));
        enemies.add(monsterFactory.create("ghost"));

        // Engine + observer
        BattleEngine engine = new BattleEngine(party, enemies);
        engine.addObserver(new ConsoleBattleLog());

        engine.start();
    }
}