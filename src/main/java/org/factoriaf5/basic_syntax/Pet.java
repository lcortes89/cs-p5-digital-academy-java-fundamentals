package org.factoriaf5.basic_syntax;

public class Pet {

    public String name;
    private int age;

    public Pet() {
    }

    public Pet(String name) {
        this.name = name;
    }

    public Pet(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

}
