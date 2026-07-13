package org.factoriaf5.data_types.non_primitive_types;

public class Car {

    // El tipo String es no primitivo
    public String brand;
    public String color;
    // Arrays
    public String[] accesories = { "radio", "bluetooth", "tv" };
    public int[] numbs = { 1, 2, 3, 4 };

    public Car(String brand) {
        this.brand = brand;
    }

    public Car(String brand, String color) {
        this.brand = brand;
        this.color = color;
    }

    public String getBrand() {
        return brand;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

}