package com.pluralsight.enumerations.beverages;

public enum SignatureBeverageType {

    VANILLA_LATTE("Vanilla Latte"),
    CARAMEL_MOCHA("Caramel Mocha"),
    DIRTY_CHAI("Dirty Chai"),
    OAT_MILK_MATCHA("Oat Milk Matcha");

    private final String name;

    SignatureBeverageType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }
}