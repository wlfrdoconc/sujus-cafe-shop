package com.pluralsight.models;

import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.beverages.*;

public class Tea extends Beverage {

    // Instance variables
    private TeaType type;
    private int sweetness;

    // Parameterized constructor
    public Tea(TeaType type, Size size,
               Temperature temperature, MilkType milk,
               int sweetness) {

        super(type.getName(), size, temperature, milk);

        this.type = type;
        setSweetness(sweetness);
    }

    // Getters and setters
    public TeaType getType() {
        return type;
    }

    public void setType(TeaType type) {
        this.type = type;
    }

    public int getSweetness() {
        return sweetness;
    }

    // Implemented validation in setSweetness to prevent invalid percentages
    public void setSweetness(int sweetness) {
        if (sweetness < 0 || sweetness > 100) {
            throw new IllegalArgumentException(
                    "Sweetness must be between 0 and 100"
            );
        }

        this.sweetness = sweetness;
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
                + " | Sweetness: " + sweetness + "%";
    }
}
