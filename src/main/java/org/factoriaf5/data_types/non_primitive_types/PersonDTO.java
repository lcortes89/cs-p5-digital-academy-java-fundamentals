package org.factoriaf5.data_types.non_primitive_types;

import java.util.Objects;

// Record se uso para almacenar datos inmutables
// DTO = Data transfert Object
public record PersonDTO(String name, String country, int age) {
    
    public PersonDTO {
        Objects.requireNonNull(name);
        Objects.requireNonNull(country);
        
        if (age == 0) {
            throw new IllegalArgumentException("Age cannot be 0");
        }
    }

}
