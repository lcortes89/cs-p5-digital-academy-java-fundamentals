package org.factoriaf5.solid.open_close.bad;

public class Invoice {

    private Float totalInvoice;

    public Invoice() {
    }

    public Float getTotal(Drink drink) {
        if (drink.getType() == "Water") {
            totalInvoice = (float) ((drink.getPrice() * 0.05) + drink.getPrice());
        }

        if (drink.getType() == "Beer") {
            totalInvoice = (float) (drink.getPrice() * 0.30) + drink.getPrice();
        }

        return totalInvoice;
    }

}
