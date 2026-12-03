package com.pluralsight.enumerations.sandwhiches;

public enum BreadType {

    // Enum constants
    WHITE("White"),
    WHEAT("Wheat"),
    SOURDOUGH("Sourdough"),
    RYE("Rye");

    // Instance variable
    private final String name;

    // Constructor
    BreadType(String name) {
        this.name = name;
    }

    // Getter
    public String getName() {
        return name;
    }
}
