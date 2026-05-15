package com.sparklybird.oodp.characters.factory;

import com.sparklybird.oodp.characters.Character;

public abstract class CharacterFactory {
    public abstract Character create(String type);
}