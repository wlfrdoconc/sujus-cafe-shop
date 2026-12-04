package com.pluralsight.enumerations.sandwiches;

public enum SignatureSandwichType {

    BACON_CLUB("Bacon Club"),
    TUNA_MELT("Tuna Melt"),
    BLT("BLT"),
    VEGGIE_DELIGHT("Veggie Delight");

    private final String name;

    SignatureSandwichType(String name) {
        this.name = name;
    }

    // Getter for the sandwich name
    public String getName() {
        return name;
    }

    // Return the formatted sandwich name
    @Override
    public String toString() {
        return name;
    }
}