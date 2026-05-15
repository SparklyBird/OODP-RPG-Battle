# ⚔️ OODP D&D RPG Battle Simulator

Auto-battle RPG simulator demonstrating **6 Gang of Four design patterns** through a D&D-style turn-based combat system where 3 heroes face off against 3 monsters including a Dragon boss.

---

## 🎯 Project Goal

Implement at least 4 non-creational GoF patterns in a working Java application. This project implements **6 patterns** (1 creational + 5 non-creational) within a cohesive auto-battle game.

---

## 🛠️ Tech Stack

- **Language:** Java 17 (Eclipse Temurin 17.0.18)
- **Build:** Maven
- **Testing:** JUnit Jupiter 5.10.2
- **IDE:** IntelliJ IDEA

---

## 📁 Project Structure

```
src/main/java/com/sparklybird/oodp/
├── Main.java                          # Entry point
├── BattleEngine.java                  # Turn loop + AI dispatch
├── characters/
│   ├── Character.java                 # Base class
│   ├── heroes/                        # Tank, Warrior, Mage
│   ├── monsters/                      # Goblin, Ghost, Dragon
│   └── factory/                       # Factory Method pattern
├── equipment/                         # Decorator pattern
├── state/                             # State pattern
├── strategy/                          # Strategy pattern
├── group/                             # Composite pattern
└── observer/                          # Observer pattern
```

---

## 🎨 Design Patterns Used

| Pattern | Type | Location | Purpose |
|---------|------|----------|---------|
| **Factory Method** | Creational | `characters/factory/` | Centralize character creation |
| **Strategy** | Behavioral | `strategy/` | Interchangeable combat actions |
| **Decorator** | Structural | `equipment/` | Stack equipment dynamically |
| **State** | Behavioral | `state/` | Status effects (poison, stun, berserk) |
| **Composite** | Structural | `group/` | Treat party as single combatant |
| **Observer** | Behavioral | `observer/` | Decoupled battle logging |

---

## ⚔️ Combat System

D&D-inspired mechanics:
- **d20 attack rolls** vs Armor Class (AC)
- **Natural 20** = critical hit (double damage)
- **Natural 1** = critical miss
- **Resource systems:** Mana (Mage) and Action Points (Tank/Warrior)
- **Status effects:** Poison (DoT), Berserk (+damage), Stunned (skip turn)

### Heroes

| Class | HP | AC | Attack | Resource |
|-------|-----|-----|--------|----------|
| 🛡️ Tank | 140 | 16 | +4 | 5 AP |
| ⚔️ Warrior | 90 | 14 | +6 | 5 AP |
| ✨ Mage | 65 | 11 | +5 | 100 MP |

### Monsters

| Type | HP | AC | Attack | Special |
|------|-----|-----|--------|---------|
| 🧌 Goblin | 35 | 13 | +5 | — |
| 👻 Ghost | 80 | 14 | +6 | — |
| 👑 🐉 Dragon | 150 | 17 | +9 | Dragon Breath (AoE) |

---

## 🧠 Smart AI Logic

Each hero uses **role-based decision making**, not random actions:

- **Tank:** Protect low-HP allies → Defend if hurt → Aggro multiple enemies → Attack
- **Warrior:** Cleave 2+ enemies → Heavy Strike high-HP target → Single Attack
- **Mage:** Heal ally <50% HP → Thunderstorm 2+ enemies → Fireball → Staff (regen)

---

## 📊 Battle Output Example

```
═══════════════════════════════════════════
                BATTLEFIELD
═══════════════════════════════════════════
      🧌 Goblin        👑 🐉 Dragon           👻 Ghost
      HP: 35/35           HP:150/150          HP: 80/80

      🛡️ Tank             ⚔️ Warrior          ✨ Mage
      HP:140/140          HP: 90/90           HP: 65/65
                                              MP:100/100
═══════════════════════════════════════════

--- Turn 1 ---
   🛡️ Tank swings at Dragon
   🎲 d20: 15 (+4 = 19) → 🛡️ Damage: 5
   ❤️ Dragon HP: 150 → 145
   ⚔️ Warrior attacks Dragon
   🎲 d20: 17 (+8 = 25) → ⚔️ Damage: 8
   ❤️ Dragon HP: 145 → 137
   ✨ Mage summons a Thunderstorm! [-35 mana]
   🎲 d20: 14
   ⚡ Goblin takes 8 (HP: 35 → 27)
   ⚡ Dragon takes 8 (HP: 137 → 129)
   ⚡ Ghost takes 5 (HP: 80 → 75)
   🐉 Dragon breathes fire on all heroes!
   🎲 d20: 9
   🔥 Tank takes 9 (HP: 140 → 131)
   🔥 Warrior takes 11 (HP: 90 → 79)
   🔥 Mage takes 13 (HP: 65 → 52)

...

=== 🏆 HEROES VICTORIOUS 🏆 ===

Final HP totals:
  Heroes:   77
  Monsters: 0
  Turns:    14
```

---

## 🧪 Statistical Testing

JUnit test runs **100 battles** and reports win rate:

```
════════════════════════════════════════════
        ⚔️  BATTLE SIMULATION RESULTS  ⚔️
════════════════════════════════════════════
  Total Battles:    100
  🏆 Hero Wins:     42 (42.0%)
  💀 Monster Wins:  58 (58.0%)
  ⏱️  Avg Turns:     21.0
════════════════════════════════════════════
```

Across 11 test runs (1,100 battles total), heroes win **~40%** of battles, demonstrating balanced game design with healthy variance (32-47%).

---

## ▶️ How to Run

### Run the Game
```bash
mvn compile exec:java -Dexec.mainClass="com.sparklybird.oodp.Main"
```
Or run `Main.java` directly from IntelliJ.

### Run Tests
```bash
mvn test
```
Or run `BattleSimulationTest.java` from IntelliJ.