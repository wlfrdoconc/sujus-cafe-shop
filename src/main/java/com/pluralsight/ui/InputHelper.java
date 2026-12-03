package com.pluralsight.ui;

import java.util.Scanner;

// Class responsible for handling and validating customer input
public class InputHelper {

    // Instance variables
    private final Scanner scanner;

    // Constructor
    public InputHelper(Scanner scanner) {
        this.scanner = scanner;
    }

    // Method to retrieve String input
    public String getString(String prompt) {

        System.out.print(prompt);

        // Remove unnecessary whitespace from customer input
        return scanner.nextLine().trim();
    }

    // Method to retrieve valid integer input
    public int getInt(String prompt) {

        while (true) {

            String input = getString(prompt);

            try {

                // Convert the customer's input into an integer
                return Integer.parseInt(input);

            } catch (NumberFormatException e) {

                // Allow the customer to retry invalid input
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    // Method to retrieve an integer within a specified range
    public int getIntInRange(String prompt, int min, int max) {

        // Validate the specified range
        if (min > max) {
            throw new IllegalArgumentException("Invalid numeric range");
        }

        while (true) {

            int input = getInt(prompt);

            // Return the input if it is within the allowed range
            if (input >= min && input <= max) {
                return input;
            }

            System.out.printf(
                    "Please enter a number between %d and %d.%n",
                    min, max
            );
        }
    }

    // Method to retrieve yes or no confirmation
    public boolean getYesNo(String prompt) {

        while (true) {

            String input = getString(prompt + " (Y/N): ");

            // Accept both abbreviated and complete responses
            if (input.equalsIgnoreCase("Y") ||
                    input.equalsIgnoreCase("Yes")) {
                return true;
            }

            if (input.equalsIgnoreCase("N") ||
                    input.equalsIgnoreCase("No")) {
                return false;
            }

            System.out.println("Invalid input. Please enter Y or N.");
        }
    }

    // Generic method to display and select enumeration options
    public <T extends Enum<T>> T selectEnum(String prompt, T[] options) {

        // Validate that options are available
        if (options == null || options.length == 0) {
            throw new IllegalArgumentException("No options available");
        }

        // Display each available option
        for (int i = 0; i < options.length; i++) {

            // Format enum names for readability
            String optionName = options[i].name().replace("_", " ");

            System.out.printf("%d) %s%n", i + 1, optionName);
        }

        // Retrieve a valid menu selection
        int selection = getIntInRange(prompt, 1, options.length);

        // Convert the customer's selection into an array index
        return options[selection - 1];
    }
}