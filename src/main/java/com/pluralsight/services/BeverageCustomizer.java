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

    // Method to create a predefined signature beverage
    public Beverage createSignatureBeverage(SignatureBeverageType type, Size size, Temperature temperature) {

        Beverage beverage;

        switch (type) {
            case VANILLA_LATTE -> {
                beverage = customizeCoffee(
                        CoffeeType.CAFFE_LATTE, size, temperature,
                        MilkType.WHOLE, false);

                addAddOn(beverage, AddOnType.VANILLA_SYRUP, 1);
            }

            case CARAMEL_MOCHA -> {
                beverage = customizeCoffee(
                        CoffeeType.MOCHA, size, temperature,
                        MilkType.WHOLE, false);

                addAddOn(beverage, AddOnType.CARAMEL_SYRUP, 1);
            }

            case DIRTY_CHAI -> {
                beverage = customizeTea(
                        TeaType.CHAI_LATTE, size, temperature,
                        MilkType.WHOLE, 100);

                addAddOn(beverage, AddOnType.ESPRESSO_SHOT, 1);
            }

            case OAT_MILK_MATCHA -> {
                beverage = customizeTea(
                        TeaType.MATCHA_LATTE, size, temperature,
                        MilkType.OAT, 100);
            }

            default -> throw new IllegalArgumentException(
                    "Invalid signature beverage type");
        }

        return beverage;
    }

    // Method to add a beverage add-on
    public void addAddOn(Beverage beverage, AddOnType type, int quantity) {

        validateBeverage(beverage);

        AddOn addOn = new AddOn(type, quantity);

        beverage.addAddOn(addOn);
    }

    // Method to remove a beverage add-on
    public void removeAddOn(Beverage beverage, AddOn addOn) {

        validateBeverage(beverage);

        beverage.removeAddOn(addOn);
    }

    // Helper method to validate a beverage
    private void validateBeverage(Beverage beverage) {
        if (beverage == null) {
            throw new IllegalArgumentException("Beverage cannot be null");
        }
    }
}