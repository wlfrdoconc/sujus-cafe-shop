package com.pluralsight.models;

import com.pluralsight.enumerations.beverages.AddOnType;

public class AddOn {

    private final AddOnType type;
    private final int quantity;

    public AddOn(AddOnType type, int quantity) {
        this.type = type;
        this.quantity = quantity;
    }

    public AddOnType getType() {
        return type;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return type.getPrice() * quantity;
    }
}