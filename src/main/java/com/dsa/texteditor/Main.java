
package com.dsa.texteditor;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        TextEditor editor = new TextEditor();

        boolean running = true;

        while (running) {

            System.out.println("\n===== AGRIPPAD TEXT EDITOR =====");
            System.out.println("1. Type text");
            System.out.println("2. Undo");
            System.out.println("3. Redo");
            System.out.println("4. View document");
            System.out.println("5. Clear document");
            System.out.println("6. Exit");

            System.out.print("\nChoose an option: ");
            System.out.flush();

            String input = scanner.nextLine().trim();

            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Invalid input. Enter a number from 1 to 6.");
                continue;
            }

            switch (choice) {

                case 1:
                    System.out.print("Enter text: ");
                    String newText = scanner.nextLine();

                    editor.type(newText);
                    System.out.println("Text added successfully.");
                    break;

                case 2:
                    editor.undo();
                    System.out.println("Undo operation completed.");
                    break;

                case 3:
                    editor.redo();
                    System.out.println("Redo operation completed.");
                    break;

                case 4:
                    System.out.println("\nCurrent document:");

                    if (editor.getDocument().isEmpty()) {
                        System.out.println("[Document is empty]");
                    } else {
                        System.out.println(editor.getDocument());
                    }
                    break;

                case 5:
                    editor.clear();
                    System.out.println("Document cleared successfully.");
                    break;

                case 6:
                    System.out.println("Thank you for using Agrippad Text Editor!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Please choose between 1 and 6.");
            }
        }

        scanner.close();
    }
}
