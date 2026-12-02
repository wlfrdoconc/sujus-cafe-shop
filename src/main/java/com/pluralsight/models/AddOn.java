package com.pluralsight.models;

import com.pluralsight.enumerations.beverages.AddOnType;

public class AddOn {

    // Instance variables
    private final AddOnType type;
    private final int quantity;

    // Parameterized constructor
    public AddOn(AddOnType type, int quantity) {

        // Updated edge cases
        if (type == null) {
            throw new IllegalArgumentException("Add-on type cannot be null");
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }

        this.type = type;
        this.quantity = quantity;
    }

    // Getters and setters
    public AddOnType getType() {
        return type;
    }

    public int getQuantity() {
        return quantity;
    }

    // Methods
    public String getName() {
        return type.getName();
    }

    public double getPrice() {
        return type.getPrice() * quantity;
    }
}