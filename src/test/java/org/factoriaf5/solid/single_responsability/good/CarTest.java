package org.factoriaf5.solid.single_responsability.good;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CarTest {

    private Car car;

    @BeforeEach
    void setUp() {
        this.car = new Car(1L, "Ford");
    }

    @Test
    void testGetBrand() {
        assertThat("Have a brand", car.getBrand(), is(equalTo("Ford")));
    }
    
    @Test
    void testGetId() {
        assertThat("Have an Id", car.getId(), is(equalTo(1L)));
    }
}
