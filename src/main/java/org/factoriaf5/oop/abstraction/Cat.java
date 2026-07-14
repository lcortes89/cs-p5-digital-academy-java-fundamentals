package org.factoriaf5.oop.abstraction;

public class Cat extends Pet {

    public Cat(String name, String bornYear) {
        super(name, bornYear);
    }

    @Override
    public String makeNoise() {
        return "Miau!!!";
    }
    
}
