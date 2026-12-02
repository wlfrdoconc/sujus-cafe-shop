package com.pluralsight.enumerations.sandwhiches;

public enum SideType {

    // Enums
    CHEF_SALAD("Chef's Salad", 9.50),
    CAESAR_SALAD("Caesar's Salad", 8.50),
    CHICKEN_CAESAR_SALAD("Chicken Caesar Salad", 9.50);

    // Variables
    private final String name;
    private final double price;

    // Constructor
    SideType(String name, double price) {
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
