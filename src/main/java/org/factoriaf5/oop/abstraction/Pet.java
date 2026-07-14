package org.factoriaf5.oop.abstraction;

public abstract class Pet {

    private String name;
    private String bornYear;

    public Pet(String name, String bornYear) {
        this.name = name;
        this.bornYear = bornYear;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBornYear() {
        return bornYear;
    }

    // Ocultamos los detalles de la implementación con métodos abstractos
    public abstract String makeNoise();

}
