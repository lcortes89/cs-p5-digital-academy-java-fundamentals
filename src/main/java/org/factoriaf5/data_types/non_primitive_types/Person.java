package org.factoriaf5.data_types.non_primitive_types;

public class Person implements IPerson {

    public Team team;

    public Person() {
    }

    public Person(Team team) {
        this.team = team;
    }

    @Override
    public void saySomthing() {
        System.out.println("Hi!!");
    }

    @Override
    public String tellMyWhy(String text) {
        System.out.println("Porque sí!!");
        return text;
    }

    @Override
    public void foo() {
        System.out.println("Foo");
    }
    
    

}
