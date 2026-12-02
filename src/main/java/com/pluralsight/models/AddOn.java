package com.pluralsight.models;

import com.pluralsight.enumerations.beverages.AddOnType;

public class AddOn {

    // Initialize variables
    private final AddOnType type;
    private final int quantity;

    // Parameterized constructor
    public AddOn(AddOnType type, int quantity) {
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
    public double getPrice() {
        return type.getPrice() * quantity;
    }
}