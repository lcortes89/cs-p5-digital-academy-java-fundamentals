package org.factoriaf5.solid.single_responsability.bad;

public class Car {
    
    private String brand;

    public Car(String brand) {
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String saveCarDB() {
        return "coche guardado en la db";
    }

}
