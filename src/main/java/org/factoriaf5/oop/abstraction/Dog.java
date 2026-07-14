package org.factoriaf5.oop.abstraction;

public class Dog extends Pet {

    public Dog(String name, String bornYear) {
        super(name, bornYear);
    }

    @Override
    public String makeNoise() {
        return "Woof!!!";
    }
    
}
