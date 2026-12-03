package com.pluralsight.services;

import com.pluralsight.models.*;
import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.beverages.*;

public class BeverageCustomizer {

    // Method to create a customized coffee
    public Coffee customizeCoffee(CoffeeType type, Size size, Temperature temperature, MilkType milk, boolean decaf) {
        return new Coffee(type, size, temperature, milk, decaf);
    }

    // Method to create a customized tea
    public Tea customizeTea(TeaType type, Size size, Temperature temperature, MilkType milk, int sweetness) {
        return new Tea(type, size, temperature, milk, sweetness);
    }

    // Method to create a customized frappe
    public Frappe customizeFrappe(FrappeType type, Size size, MilkType milk) {
        return new Frappe(type, size, milk);
    }

    // Method to create a customized smoothie
    public Smoothie customizeSmoothie(SmoothieType type, Size size, MilkType milk) {
        return new Smoothie(type, size, milk);
    }

    // Method to add a beverage add-on
    public void addAddOn(Beverage beverage, AddOnType type, int quantity) {

        // Ensures beverage exists before customizing
        validateBeverage(beverage);

        // Create an add-on using the selected type and quantity
        AddOn addOn = new AddOn(type, quantity);

        // Add the add-on to the beverage's existing add-on list
        beverage.addAddOn(addOn);
    }

    // Method to remove a beverage add-on
    public void removeAddOn(Beverage beverage, AddOn addOn) {

        // Ensures beverage exists before removing an add-on
        validateBeverage(beverage);

        // Remove the selected add-on from the beverage
        beverage.removeAddOn(addOn);
    }

    // Helper method to validate a beverage
    private void validateBeverage(Beverage beverage) {
        if (beverage == null) {
            throw new IllegalArgumentException("Beverage cannot be null");
        }
    }
}