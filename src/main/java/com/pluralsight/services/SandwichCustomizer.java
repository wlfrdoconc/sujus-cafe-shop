package com.pluralsight.services;

import com.pluralsight.models.*;
import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.sandwiches.*;

public class SandwichCustomizer {

    // Method to create a customized sandwich
    public Sandwich customizeSandwich(Size size, BreadType bread, boolean toasted, IncludedSideType includedSide) {

        // Create a sandwich using the customer's selected preferences
        return new Sandwich("Custom Sandwich", size, bread, toasted, includedSide);
    }

    // Method to create a predefined signature sandwich
    public Sandwich createSignatureSandwich(
            SignatureSandwichType type,
            Size size,
            BreadType bread,
            boolean toasted,
            IncludedSideType includedSide) {

        Sandwich sandwich = new Sandwich(
                type.getName(), size, bread, toasted, includedSide
        );

        switch (type) {

            case BACON_CLUB -> {
                addTopping(sandwich, ToppingType.EXTRA_MEAT, 1);
                addTopping(sandwich, ToppingType.EXTRA_BACON, 1);
                addTopping(sandwich, ToppingType.LETTUCE, 1);
                addTopping(sandwich, ToppingType.TOMATO, 1);
                addTopping(sandwich, ToppingType.MAYONNAISE, 1);
            }

            case TUNA_MELT -> {
                addTopping(sandwich, ToppingType.EXTRA_TUNA, 1);
                addTopping(sandwich, ToppingType.EXTRA_CHEESE, 1);
                addTopping(sandwich, ToppingType.MAYONNAISE, 1);
            }

            case BLT -> {
                addTopping(sandwich, ToppingType.EXTRA_BACON, 1);
                addTopping(sandwich, ToppingType.LETTUCE, 1);
                addTopping(sandwich, ToppingType.TOMATO, 1);
                addTopping(sandwich, ToppingType.MAYONNAISE, 1);
            }

            case VEGGIE_DELIGHT -> {
                addTopping(sandwich, ToppingType.EXTRA_AVOCADO, 1);
                addTopping(sandwich, ToppingType.LETTUCE, 1);
                addTopping(sandwich, ToppingType.TOMATO, 1);
                addTopping(sandwich, ToppingType.ONION, 1);
            }
        }

        return sandwich;
    }

    // Method to add a sandwich topping
    public void addTopping(Sandwich sandwich, ToppingType type, int quantity) {

        // Ensure the sandwich exists before customizing
        validateSandwich(sandwich);

        // Create a topping using the selected type and quantity
        Topping topping = new Topping(type, quantity);

        // Add the topping to the sandwich's existing topping list
        sandwich.addTopping(topping);
    }

    // Method to remove a sandwich topping
    public void removeTopping(Sandwich sandwich, Topping topping) {

        // Ensure the sandwich exists before removing a topping
        validateSandwich(sandwich);

        // Remove the selected topping from the sandwich
        sandwich.removeTopping(topping);
    }

    // Helper method to validate a sandwich
    private void validateSandwich(Sandwich sandwich) {

        // Prevent customization of a nonexistent sandwich
        if (sandwich == null) {
            throw new IllegalArgumentException("Sandwich cannot be null");
        }
    }
}
