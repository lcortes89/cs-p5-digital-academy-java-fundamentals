package org.factoriaf5;

import org.factoriaf5.basic_syntax.Pet;

/**
 * Hello world!
 */
public final class App {
    private App() {
    }

    /**
     * Says hello to the world.
     * @param args The arguments of the program.
     */
    public static void main(String[] args) {
        System.out.println(args.length);

        Pet anonymous = new Pet();
        Pet max = new Pet("Max");
        Pet garfield = new Pet("Garfield", 10);

        

        // System.out.println("Hello World!");
        // System.out.println(garfield.name);
        // System.out.println(garfield.getAge());
    }
}
