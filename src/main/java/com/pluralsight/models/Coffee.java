package com.pluralsight.models;

import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.beverages.Temperature;
import com.pluralsight.enumerations.beverages.MilkType;
import com.pluralsight.enumerations.beverages.CoffeeType;

public class Coffee extends Beverage {

    // Initialize variables
    private CoffeeType type;
    private boolean decaf;

    // Parameterized constructor
    public Coffee(CoffeeType type, Size size,
                  Temperature temperature, MilkType milk,
                  boolean decaf) {

        super(type.getName(), size, temperature, milk);

        this.type = type;
        this.decaf = decaf;
    }

    // Getters and setters
    public CoffeeType getType() {
        return type;
    }

    public void setType(CoffeeType type) {
        this.type = type;
    }

    public boolean isDecaf() {
        return decaf;
    }

    public void setDecaf(boolean decaf) {
        this.decaf = decaf;
    }

    // Methods
    @Override
    public double getPrice() {
        return type.getPrice(getSize(), getTemperature())
                + getAddOnTotal();
    }

    @Override
    public String getDescription() {
        return getSize() + " " + getTemperature() + " "
                + type.getName()
                + (decaf ? " (Decaf)" : "");
    }
}
