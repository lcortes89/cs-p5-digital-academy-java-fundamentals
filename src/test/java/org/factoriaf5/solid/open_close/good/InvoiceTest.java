package org.factoriaf5.solid.open_close.good;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class InvoiceTest {

    private Water water;
    private Beer beer;
    private Juice juice;
    private Invoice invoice;

    @BeforeEach
    void setUp() {
        juice = new Juice("Naranja", "Natural", 10f);
        water = new Water("Aquarel", "Sin gas", 1f);
        beer = new Beer("Mahou", "radler", 0.5f);
        invoice = new Invoice();

    }

    @Test
    void testGetTotalWater() {
        Float total = invoice.getTotal(water);
        assertThat(total, is(1.05f));
    }

    @Test
    void testGetTotalBeer() {
        Float total = invoice.getTotal(beer);
        assertThat(total, is(0.65f));
    }

    @Test
    void testGetTotalJuice() {
        Float total = invoice.getTotal(juice);
        assertThat(total, is(10.1f));
    }

}
