package com.sparklybird.oodp.observer;

public class BattleEvent {
    public enum Type {
        TURN_START,
        ATTACK,
        DAMAGE,
        HEAL,
        DEATH,
        STATE_CHANGE,
        BATTLE_END
    }

    private final Type type;
    private final String message;

    public BattleEvent(Type type, String message) {
        this.type = type;
        this.message = message;
    }

    public Type getType() {
        return type;
    }

    public String getMessage() {
        return message;
    }
}