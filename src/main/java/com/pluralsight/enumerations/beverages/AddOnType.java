package com.pluralsight.enumerations.beverages;

public enum AddOnType {
    ESPRESSO_SHOT("Extra Espresso Shot", 0.75),
    VANILLA_SYRUP("Vanilla Syrup", 0.80),
    CARAMEL_SYRUP("Caramel Syrup", 0.80),
    HAZELNUT_SYRUP("Hazelnut Syrup", 0.80);

    private final String name;
    private final double price;

    AddOnType(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}
