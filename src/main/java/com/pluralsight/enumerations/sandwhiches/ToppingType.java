package com.pluralsight.enumerations.sandwhiches;

public enum ToppingType {

    // Regular toppings
    LETTUCE("Lettuce", 0.00),
    TOMATO("Tomato", 0.00),
    ONION("Onion", 0.00),

    // Condiments
    MAYONNAISE("Mayonnaise", 0.00),
    MUSTARD("Mustard", 0.00),

    // Premium toppings
    EXTRA_MEAT("Extra Meat", 1.59),
    EXTRA_TUNA("Extra Tuna", 1.59),
    EXTRA_AVOCADO("Extra Avocado", 1.59),
    EXTRA_BACON("Extra Bacon", 1.59),
    EXTRA_CHEESE("Extra Cheese", 0.89);

    // Instance variables
    private final String name;
    private final double price;

    // Constructor
    ToppingType(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // Getters
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}
