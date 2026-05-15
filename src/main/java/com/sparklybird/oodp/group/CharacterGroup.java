package com.sparklybird.oodp.group;

import com.sparklybird.oodp.characters.Character;

import java.util.ArrayList;
import java.util.List;

public class CharacterGroup implements Combatant {
    private final String groupName;
    private final List<Character> members = new ArrayList<>();
    public CharacterGroup(String groupName) {
        this.groupName = groupName;
    }

    public void add(Character character) {
        members.add(character);
    }

    public void remove(Character character) {
        members.remove(character);
    }

    public List<Character> getMembers() {
        return members;
    }

    public List<Character> getAliveMembers() {
        return members.stream()
                .filter(Character::isAlive)
                .toList();
    }

    @Override
    public boolean isAlive() {
        return members.stream().anyMatch(Character::isAlive);
    }

    @Override
    public int getTotalHp() {
        return members.stream().mapToInt(Character::getHp).sum();
    }

    @Override
    public String getDisplayName() {
        return groupName;
    }

    public void printStatus() {
        System.out.println("=== " + groupName + " ===");
        for (Character c : members) {
            String status = c.isAlive() ? "" : " [DEAD]";
            System.out.println("   " + c.getEmoji() + " " + c.getName()
                    + " HP: " + c.getHp() + "/" + c.getMaxHp() + status);
        }
    }
}