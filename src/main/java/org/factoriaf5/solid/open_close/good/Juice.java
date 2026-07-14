package org.factoriaf5.solid.open_close.good;

public class Juice implements InterfaceDrink {

     private String name;
    private String type;
    private Float price;
    private Float tax = 0.01f;

    public Juice(String name, String type, Float price) {
        this.name = name;
        this.type = type;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setPrice(Float price) {
        this.price = price;
    }

    public Float getTax() {
        return tax;
    }

    public void setTax(Float tax) {
        this.tax = tax;
    }

    @Override
    public float getPrice() {
        Float totalPrice = (price * tax) + price;
        return totalPrice;
    }
    
}
