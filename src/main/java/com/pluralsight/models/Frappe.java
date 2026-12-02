package com.pluralsight.models;

import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.beverages.*;

public class Frappe extends Beverage {

    // Initialize variables
    private FrappeType type;

    // Parameterized Constructor
    public Frappe(FrappeType type, Size size, MilkType milk) {
        super(type.getName(), size, Temperature.BLENDED, milk);

        this.type = type;
    }

    // Getters and setters
    public FrappeType getType() {
        return type;
    }

    public void setType(FrappeType type) {
        this.type = type;
    }

    // Methods
    @Override
    public double getPrice() {
        return type.getPrice(getSize())
                + getAddOnTotal();
    }

    @Override
    public String getDescription() {
        return getSize() + " " + getTemperature() + " "
                + type.getName();
    }
}
