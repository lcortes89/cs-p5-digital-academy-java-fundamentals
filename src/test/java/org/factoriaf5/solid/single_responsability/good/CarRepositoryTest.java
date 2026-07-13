package org.factoriaf5.solid.single_responsability.good;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CarRepositoryTest {

    private Car car;
    private CarRepository repository;

    @BeforeEach
    void setUp() {
        car = new Car(1L, "Ferrari");
        repository = new CarRepository();
    }
    
    @Test
    void testSave() {
        String result = repository.save(car);
        assertThat(result, is(equalTo("guardar en DB el coche con marca Ferrari")));
    }
    
    @Test
    void testDelete() {
        String result = repository.delete(1L);
        assertThat(result, is(equalTo("Coche con identificador número 1 borrado.")));
    }
}
