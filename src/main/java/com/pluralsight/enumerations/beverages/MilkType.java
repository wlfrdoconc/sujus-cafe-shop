package com.pluralsight.enumerations.beverages;

public enum MilkType {
    // Enum constants
    WHOLE("Whole Milk"),
    NONFAT("Nonfat Milk"),
    ALMOND("Almond Milk"),
    COCONUT("Coconut Milk"),
    SOY("Soy Milk"),
    OAT("Oat Milk"),
    NONE("No Milk");

    // Instance variable
    private final String name;

    // Constructor
    MilkType(String name) {
        this.name = name;
    }

    // Getter
    public String getName() {
        return name;
    }
}
