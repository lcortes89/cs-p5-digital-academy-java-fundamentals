package org.factoriaf5.mvc.views;

import java.util.InputMismatchException;
import java.util.Scanner;

public class HomeView {

    private static final Scanner SCANNER = new Scanner(System.in);

    public static void printMenu() {

        // Bloque de texto
        String text = """
                Mi colección:
                1. Añadir un personaje
                5. Salir
                ----------------------------
                Seleccione una opción (1-5):
                """;

        System.out.print(text);

        // Solicitamos un número al usuario
        String input = SCANNER.nextLine();

        try {

            int option = Integer.parseInt(input);

            if (option < 1 || option > 5)
                throw new InputMismatchException("Número introducido fuera de rango");

            if (option == 1) CharacterPostView.printStoreMenu();

            if (option == 5) out();

        } catch (Exception e) {
            System.out.println("\nDebe introducir un valor válido (1-5). " + e.getMessage() + "\n");
            printMenu();
        }
    }

    private static void out() {
        SCANNER.close();
    }

}
