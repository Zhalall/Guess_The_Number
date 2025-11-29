package org.example;

import java.util.Scanner;

public class Input {

    public static int readInt(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Введите число!");
            }
        }
    }
}