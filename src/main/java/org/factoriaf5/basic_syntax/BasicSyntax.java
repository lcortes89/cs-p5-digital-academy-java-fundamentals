// estructura de un archivo de java
// package
// Package Naming - https://docs.oracle.com/javase/tutorial/java/package/namingpkgs.html
package org.factoriaf5.basic_syntax;

// imports
// import java.util.List;

// Identificador de clase - PascalCase
public class BasicSyntax {

    // Constantes
    private static final String PI = "3.14";

    // Atributos - camelCase
    public int age = 2;
    private boolean isAnOldMan = false;
    protected String name = "Juan";
    
    // Constructor
    public BasicSyntax() {
    }

    // Contructores - Sobrecarga de constructores
    public BasicSyntax(int age, boolean isAnOldMan, String name) {
        this.age = age;
        this.isAnOldMan = isAnOldMan;
        this.name = name;
    }

    // Getters y Setters
    public static String getPi() {
        return PI;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public boolean isAnOldMan() {
        return isAnOldMan;
    }

    public void setAnOldMan(boolean isAnOldMan) {
        this.isAnOldMan = isAnOldMan;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Métodos
    public void makeAnAction() {
        // Depende de ... System - Más díficil de testear
        System.out.println("Estoy haciendo una acción");
    }

    // Métodos siempre en camelCase
    public String sayHello() {
        return "Hello";
    }  

}
