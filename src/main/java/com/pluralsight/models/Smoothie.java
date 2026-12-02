package com.pluralsight.models;

import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.beverages.*;

public class Smoothie extends Beverage {

    // Initialize variables
    private SmoothieType type;

    // Parameterized constructor
    public Smoothie(SmoothieType type, Size size, MilkType milk) {
        super(type.getName(), size, Temperature.BLENDED, milk);

        this.type = type;
    }

    // Getters and setters
    public SmoothieType getType() {
        return type;
    }

    public void setType(SmoothieType type) {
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