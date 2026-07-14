package org.factoriaf5.mvc.controllers;

import org.factoriaf5.mvc.dtos.CharacterDTO;
import org.factoriaf5.mvc.mappers.CharacterMapper;
import org.factoriaf5.mvc.models.CharacterModel;
import org.factoriaf5.mvc.repositories.CharacterRepository;
import org.factoriaf5.mvc.views.HomeView;

public class CharacterController {

    private CharacterRepository repository = new CharacterRepository();
    
    public void StoreCharacter(CharacterDTO characterDTO) {
        // CharacterModel character = new CharacterModel(characterDTO.name());
        CharacterModel character = CharacterMapper.toEntity(characterDTO);
        // System.out.println("<----- Character name: " + character.getName());
        repository.StoreCharacter(character);
        HomeView.printMenu();
    }

}
