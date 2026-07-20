package org.factoriaf5.oop.persona;

import java.time.LocalDate;

public class Persona {
    String nombre;
    String apellido;
    String numeroDocumento;
    int anioNacimiento;

    public Persona(String nombre, String apellido, String numeroDocumento, int anioNacimiento) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.numeroDocumento = numeroDocumento;
        this.anioNacimiento = anioNacimiento;
    }

    public int calcularEdad() {
        int anioActual = LocalDate.now().getYear();
        return anioActual - this.anioNacimiento;
    }
}