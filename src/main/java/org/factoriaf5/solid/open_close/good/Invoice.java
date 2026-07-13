package org.factoriaf5.solid.open_close.good;

public class Invoice {
    
    private Float totalInvoice;

    public Invoice() {
    }

    public Float getTotal(InterfaceDrink drink) {
        
        totalInvoice = drink.getPrice();
        return totalInvoice;

    }

}
