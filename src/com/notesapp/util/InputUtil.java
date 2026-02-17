package com.notesapp.util;

import java.util.Scanner;

public class InputUtil {
    private static final Scanner scanner = new Scanner(System.in);

    // Reads a string and ensures it's not empty
    public static String readString(String prompt) {
        System.out.print(prompt);
        while (true) {
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.print("Input cannot be empty. Try again: ");
        }
    }

    // Reads an integer safely. Never crashes.
    public static int readInt(String prompt) {
        System.out.print(prompt);
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid number. Please enter digits only: ");
            }
        }
    }

    // Close scanner on app exit
    public static void close() {
        scanner.close();
    }
}
