package org.factoriaf5.solid.single_responsability.good;

public class Car {
    
    private Long id;
    private String brand;

    public Car(String brand) {
        this.brand = brand;
    }

    public Car(Long id, String brand) {
        this.id = id;
        this.brand = brand;
    }

    public Long getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

}
