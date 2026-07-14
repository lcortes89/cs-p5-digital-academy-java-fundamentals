package org.factoriaf5.mvc.mappers;

import org.factoriaf5.mvc.dtos.CharacterDTO;
import org.factoriaf5.mvc.models.CharacterModel;

public class CharacterMapper {
    
    public static CharacterModel toEntity(CharacterDTO dto) {
        CharacterModel characterModel = new CharacterModel(dto.name());
        return characterModel;
    }

    public static CharacterDTO tDto(CharacterModel model) {
       CharacterDTO dto = new CharacterDTO(model.getName());
       return dto;
    }

}
