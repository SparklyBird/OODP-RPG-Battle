package com.sparklybird.oodp.characters;

import com.sparklybird.oodp.group.Combatant;
import com.sparklybird.oodp.state.CharacterState;
import com.sparklybird.oodp.state.NormalState;

import java.util.HashMap;
import java.util.Map;

public abstract class Character implements Combatant {
    protected String name;
    protected String emoji;
    protected int hp;
    protected int maxHp;
    protected int armorClass;
    protected int attackBonus;
    protected int damageDie;
    protected int damageBonus;
    protected int tempArmorBonus = 0;
    protected int mana = 0;
    protected int maxMana = 0;
    protected int actionPoints = 0;
    protected int maxActionPoints = 0;
    protected CharacterState state = new NormalState();
    protected Map<String, Integer> cooldowns = new HashMap<>();

    public Character(String name, String emoji, int hp, int armorClass,
                     int attackBonus, int damageDie, int damageBonus) {
        this.name = name;
        this.emoji = emoji;
        this.hp = hp;
        this.maxHp = hp;
        this.armorClass = armorClass;
        this.attackBonus = attackBonus;
        this.damageDie = damageDie;
        this.damageBonus = damageBonus;
    }

    public String getName() { return name; }
    public String getEmoji() { return emoji; }
    public int getHp() { return hp; }
    public int getMaxHp() { return maxHp; }
    public int getArmorClass() { return armorClass; }
    public int getAttackBonus() { return attackBonus; }
    public int getDamageDie() { return damageDie; }
    public int getDamageBonus() { return damageBonus; }
    public int getMana() { return mana; }
    public int getMaxMana() { return maxMana; }
    public int getActionPoints() { return actionPoints; }
    public int getMaxActionPoints() { return maxActionPoints; }

    public boolean isAlive() {
        return hp > 0;
    }

    public void takeDamage(int damage) {
        hp = Math.max(0, hp - damage);
    }

    public void heal(int amount) {
        hp = Math.min(maxHp, hp + amount);
    }

    public void modifyArmorClass(int delta) {
        armorClass += delta;
    }

    public void addTempArmorBonus(int bonus) {
        this.tempArmorBonus += bonus;
        this.armorClass += bonus;
    }

    public void clearTempArmorBonus() {
        this.armorClass -= tempArmorBonus;
        this.tempArmorBonus = 0;
    }

    public boolean spendMana(int amount) {
        if (mana < amount) return false;
        mana -= amount;
        return true;
    }

    public void restoreMana(int amount) {
        mana = Math.min(maxMana, mana + amount);
    }

    public boolean spendActionPoints(int amount) {
        if (actionPoints < amount) return false;
        actionPoints -= amount;
        return true;
    }

    public void restoreActionPoints(int amount) {
        actionPoints = Math.min(maxActionPoints, actionPoints + amount);
    }

    public void setCooldown(String actionName, int turns) {
        cooldowns.put(actionName, turns);
    }
    public int getCooldown(String actionName) {
        return cooldowns.getOrDefault(actionName, 0);
    }
    public boolean isOnCooldown(String actionName) {
        return getCooldown(actionName) > 0;
    }
    public void tickCooldowns() {
        cooldowns.replaceAll((k, v) -> Math.max(0, v - 1));
    }
    public CharacterState getState() {
        return state;
    }
    public void setState(CharacterState state) {
        this.state = state;
        System.out.println("   ⚡ " + name + " is now " + state.getName());
    }

    public void onTurnStart() {
        state.onTurnStart(this);
    }

    @Override
    public int getTotalHp() {
        return hp;
    }

    @Override
    public String getDisplayName() {
        return emoji + " " + name;
    }
}