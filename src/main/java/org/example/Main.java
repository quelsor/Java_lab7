package org.example;

import java.util.Scanner;

public class Main {
    private static void printLine() {
        String line = String.valueOf('-').repeat(40);
        System.out.println(line);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String continueInput;

        do {
            System.out.print("Enter string: ");
            String input = scanner.nextLine();

            String result = MinUniqueCharactersWordFinder.find(input);
            if (result == null) {
                System.out.println("There are no words in your string");
            } else {
                System.out.println("Word with min unique characters: " + result);
            }

            System.out.print("Do you want to run program again? (y/n): ");
            continueInput = scanner.nextLine().trim().toLowerCase();

            printLine();
        } while (continueInput.equals("y") || continueInput.equals("yes"));

        scanner.close();

        if (!continueInput.equals("n") && !continueInput.equals("no")) {
            System.out.println("Will exit program as input is invalid");
        }
    }
}
