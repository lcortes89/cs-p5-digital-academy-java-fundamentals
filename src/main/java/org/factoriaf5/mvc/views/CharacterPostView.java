package org.factoriaf5.mvc.views;

import java.util.InputMismatchException;
import java.util.Scanner;

import org.factoriaf5.mvc.controllers.CharacterController;
import org.factoriaf5.mvc.dtos.CharacterDTO;

public class CharacterPostView {
    
    private static final CharacterController CONTROLLER = new CharacterController();
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void printStoreMenu() {
        System.out.println("----------------------------");
        System.out.println("Ingrese el nombre del personaje:");
        String input = SCANNER.nextLine();

        try {

            if (input.isBlank()) throw new InputMismatchException("Debe introducir un valor válido\n");
            if (input.length() < 2) throw new RuntimeException("Valor introducido incorrecto. El nombre debe contener mínimo 2 carácteres\n");

            CharacterDTO character = new CharacterDTO(input);
            CONTROLLER.StoreCharacter(character);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            printStoreMenu();
        }
    }

}
