package com.pluralsight.enumerations.sandwhiches;

public enum IncludedSideType {

    // Enum constants
    CHIPS("Chips"),
    PICKLE("Pickle"),
    NONE("No Side");

    // Instance variable
    private final String name;

    // Constructor
    IncludedSideType(String name) {
        this.name = name;
    }

    // Getter
    public String getName() {
        return name;
    }
}