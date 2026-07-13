package org.factoriaf5.strings;

import java.text.MessageFormat;

public class HandlerStrings {
    
    @SuppressWarnings("unused")
    public void createString() {
        String name = "pepa";
        String city = new String("Paris");

        // Bloque de texto
        String text = """
                Esta es una cadena
                que ocupa varias líneas
                de texto.
                """;
    }

    public void doSomething() {
        String pepa = "pepa";
        String pepe = "pepe";

        pepa.length(); // 4
        pepa.charAt(0); // p
        pepa.toLowerCase();
        pepa.toUpperCase();
        pepa.trim(); // " pepe "
        pepa.replace(pepa.charAt(1), 'o');

        pepa.equals(pepe); // false
    }

    public void createStringsUsingTemplateStrings() {

        // Concatenation
        String animal = "dog";
        Integer quantity = 1;
        String name = "Max";

        String phrase = "I have " + quantity + " " + animal + " and his name is " + name;
        System.out.println(phrase);

        // StringBuilder
        StringBuilder phrase2 = new StringBuilder();
        phrase2.append("I have ")
                .append(quantity.toString())
                .append(" " + animal)
                .append(" and his name is ")
                .append(name);
        System.out.println(phrase2);

        // String::format
        String phrase3 = String.format("I have %d %s and his name is %s", quantity, animal, name);
        System.out.println(phrase3);

        // MessageFormat (java.text)
        String phrase4 = MessageFormat.format("I have {0} {1} and his name is {2}", quantity, animal, name);
        System.out.println(phrase4);
    }

}
