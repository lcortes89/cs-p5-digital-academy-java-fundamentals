package org.factoriaf5.oop.persona;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.CoreMatchers.is;

public class PersonaTest {

    @Test
    public void constructor_sets_nombre_correctly() {
        Persona persona = new Persona("Juan", "Perez", "12345678", 1990);
        assertThat(persona.nombre, is("Juan"));
    }

    @Test
    public void constructor_sets_apellido_correctly() {
        Persona persona = new Persona("Juan", "Perez", "12345678", 1990);
        assertThat(persona.apellido, is("Perez"));
    }

    @Test
    public void constructor_sets_numeroDocumento_correctly() {
        Persona persona = new Persona("Juan", "Perez", "12345678", 1990);
        assertThat(persona.numeroDocumento, is("12345678"));
    }

    @Test
    public void constructor_sets_anioNacimiento_correctly() {
        Persona persona = new Persona("Juan", "Perez", "12345678", 1990);
        assertThat(persona.anioNacimiento, is(1990));
    }

    @Test
    public void calcularEdad_returns_correct_age() {
        Persona persona = new Persona("Juan", "Perez", "12345678", 1990);
        int anioActual = LocalDate.now().getYear();
        int edadEsperada = anioActual - 1990;
        assertThat(persona.calcularEdad(), is(edadEsperada));
    }
}