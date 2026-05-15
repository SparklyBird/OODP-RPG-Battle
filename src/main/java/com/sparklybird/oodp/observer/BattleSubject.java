package com.sparklybird.oodp.observer;

public interface BattleSubject {
    void addObserver(BattleObserver observer);
    void removeObserver(BattleObserver observer);
    void notifyObservers(BattleEvent event);
}