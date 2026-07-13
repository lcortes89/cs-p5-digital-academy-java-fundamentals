package org.factoriaf5.mvc.database;

import java.util.ArrayList;
import java.util.List;

import org.factoriaf5.mvc.models.CharacterModel;

public class StreetFightersInMemoryDatabase {
    
    private List<CharacterModel> characters;

    public StreetFightersInMemoryDatabase() {
        this.characters = new ArrayList<>();
    }

    public void StoreCharacter(CharacterModel charater) {
        characters.add(charater);
        System.out.println(characters.size());
    }

}
