package com.sparklybird.oodp.observer;

public class ConsoleBattleLog implements BattleObserver {
    @Override
    public void onEvent(BattleEvent event) {
        switch (event.getType()) {
            case TURN_START -> System.out.println("\n--- " + event.getMessage() + " ---");
            case ATTACK -> System.out.println("   ⚔️ " + event.getMessage());
            case DAMAGE -> System.out.println("   💥 " + event.getMessage());
            case HEAL -> System.out.println("   ✨ " + event.getMessage());
            case DEATH -> System.out.println("   💀 " + event.getMessage());
            case STATE_CHANGE -> System.out.println("   ⚡ " + event.getMessage());
            case BATTLE_END -> System.out.println("\n=== " + event.getMessage() + " ===");
        }
    }
}