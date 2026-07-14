package org.factoriaf5.mvc.mappers;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.isA;
import org.factoriaf5.mvc.dtos.CharacterDTO;
import org.factoriaf5.mvc.models.CharacterModel;
import org.junit.jupiter.api.Test;

public class CharacterMapperTest {

    @Test
    void testToEntity() {
        CharacterDTO dto = new CharacterDTO("Ken");
        CharacterModel ken = CharacterMapper.toEntity(dto);

        assertThat(ken, isA(CharacterModel.class));
        assertThat(ken.getName(), is(equalTo(dto.name())));
    }

    @Test
    void testToDto() {
        CharacterModel model = new CharacterModel("Bison");
        CharacterDTO dto = CharacterMapper.tDto(model);

        assertThat(dto, isA(CharacterDTO.class));
        assertThat(dto.name(), is(equalTo(model.getName())));
    }
}
