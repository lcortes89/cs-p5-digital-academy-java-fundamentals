package org.factoriaf5.mvc.repositories;

import org.factoriaf5.mvc.database.StreetFightersInMemoryDatabase;
import org.factoriaf5.mvc.models.CharacterModel;

public class CharacterRepository {
    
    private StreetFightersInMemoryDatabase db;

    public CharacterRepository() {
        this.db = new StreetFightersInMemoryDatabase();
    }

    public void StoreCharacter(CharacterModel character) {
        db.StoreCharacter(character);
    }

}
