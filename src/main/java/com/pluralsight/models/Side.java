package com.pluralsight.models;

import com.pluralsight.enumerations.sandwhiches.SideType;

public class Side extends MenuItem{

    // Instance variable
    private final SideType type;

    // Constructor
    public Side(SideType type) {
        super(type.getName());
        this.type = type;
    }

    // Getter
    public SideType getType() {
        return type;
    }

    // Methods
    @Override
    public double getPrice() {
        return type.getPrice();
    }

    @Override
    public String getDescription() {
        return type.getName();
    }

}
