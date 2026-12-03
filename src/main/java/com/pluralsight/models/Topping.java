package com.pluralsight.models;

import com.pluralsight.enumerations.sandwiches.ToppingType;

public class Topping {

    // Instance variables
    private ToppingType type;
    private int quantity;

    // Constructor
    public Topping(ToppingType type, int quantity) {

        // Validate the topping type
        if (type == null) {
            throw new IllegalArgumentException("Topping type cannot be null");
        }

        // Throws error message when user enters a quantity less than zero
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero");
        }

        this.type = type;
        this.quantity = quantity;
    }

    // Getters

    public ToppingType getType() {
        return type;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getName() {
        return type.getName();
    }

    public double getPrice() {
        return type.getPrice() * quantity;
    }
}
