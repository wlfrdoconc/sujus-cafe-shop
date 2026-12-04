package com.pluralsight.ui.screens;

import com.pluralsight.services.SandwichCustomizer;
import com.pluralsight.services.OrderManager;
import com.pluralsight.ui.InputHelper;
import com.pluralsight.ui.Screen;

import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.sandwiches.*;
import com.pluralsight.models.Sandwich;

public class SandwichScreen implements Screen {

    // Instance variables
    private final InputHelper inputHelper;
    private final SandwichCustomizer sandwichCustomizer;
    private final OrderManager orderManager;

    // Constructor
    public SandwichScreen(InputHelper inputHelper,
                          SandwichCustomizer sandwichCustomizer,
                          OrderManager orderManager) {

        this.inputHelper = inputHelper;
        this.sandwichCustomizer = sandwichCustomizer;
        this.orderManager = orderManager;
    }

    // Override Screen's displayScreen method
    @Override
    public void displayScreen() {

        System.out.println("\n========== NEW SANDWICH ==========");
        System.out.println("1) Customize Sandwich");
        System.out.println("2) Add Signature Sandwich");
        System.out.println("0) Go Back");

        int choice = inputHelper.getIntInRange(
                "Select an option: ", 0, 2
        );

        if (choice == 0) {
            return;
        }

        // Select signature sandwich if applicable
        SignatureSandwichType signatureType = null;

        if (choice == 2) {

            System.out.println("\n========== SIGNATURE SANDWICHES ==========");

            signatureType = inputHelper.selectEnum(
                    "Select signature sandwich: ",
                    SignatureSandwichType.values()
            );
        }

        // Select sandwich size
        System.out.println("\nSelect Sandwich Size:");

        Size size = inputHelper.selectEnum(
                "Select size: ", Size.values()
        );

        // Select bread type
        System.out.println("\nSelect Bread Type:");

        BreadType bread = inputHelper.selectEnum(
                "Select bread: ", BreadType.values()
        );

        // Select toasted option
        boolean toasted = inputHelper.getYesNo(
                "\nWould you like your sandwich toasted?"
        );

        // Select included side
        System.out.println("\nSelect Included Side:");

        IncludedSideType includedSide = inputHelper.selectEnum(
                "Select side: ", IncludedSideType.values()
        );

        // Create the selected sandwich
        Sandwich sandwich;

        if (choice == 1) {

            sandwich = sandwichCustomizer.customizeSandwich(
                    size, bread, toasted, includedSide
            );

        } else {

            sandwich = sandwichCustomizer.createSignatureSandwich(
                    signatureType, size, bread, toasted, includedSide
            );
        }

        // Customize sandwich toppings
        customizeToppings(sandwich);

        // Display the completed sandwich
        System.out.println("\n========== SANDWICH SUMMARY ==========");
        System.out.println(sandwich.getDescription());
        System.out.printf("Total: $%.2f%n", sandwich.getPrice());

        // Confirm and add the sandwich to the current order
        if (inputHelper.getYesNo("Add sandwich to order?")) {

            orderManager.addItem(sandwich);

            System.out.println("Sandwich added successfully!");

        } else {

            System.out.println("Sandwich order cancelled.");
        }
    }

    // Method to customize sandwich toppings
    private void customizeToppings(Sandwich sandwich) {

        while (inputHelper.getYesNo(
                "\nWould you like to add a topping?")) {

            System.out.println("\n========== TOPPINGS ==========");

            // Select topping type
            ToppingType type = inputHelper.selectEnum(
                    "Select topping: ", ToppingType.values()
            );

            // Select topping quantity
            int quantity = inputHelper.getIntInRange(
                    "Enter quantity: ", 1, 10
            );

            // Add the selected topping to the sandwich
            sandwichCustomizer.addTopping(
                    sandwich, type, quantity
            );

            System.out.println("Topping added successfully!");

            // Display the updated sandwich price
            System.out.printf(
                    "Current price: $%.2f%n",
                    sandwich.getPrice()
            );
        }
    }
}
