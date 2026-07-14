package org.factoriaf5.mvc.database;

import java.util.HashMap;
import java.util.Map;

import org.factoriaf5.mvc.models.CharacterModel;

public class StreetFightersInMemoryDatabase {

    private Map<Integer, CharacterModel> characters;

    public StreetFightersInMemoryDatabase() {
        this.characters = new HashMap<>();
    }

    public void StoreCharacter(CharacterModel charater) {
        characters.put(characters.size() + 1, charater);
    }

}
