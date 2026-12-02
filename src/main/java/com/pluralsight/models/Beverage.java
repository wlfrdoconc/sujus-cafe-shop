package com.pluralsight.models;

import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.beverages.Temperature;
import com.pluralsight.enumerations.beverages.MilkType;

import java.util.ArrayList;
import java.util.List;

public abstract class Beverage extends MenuItem {

    // Instance variables
    private Size size;
    private Temperature temperature;
    private MilkType milk;
    private final List<AddOn> addOns;

    // Parameterized constructor
    public Beverage(String name, Size size,
                    Temperature temperature, MilkType milk) {
        super(name);

        this.size = size;
        this.temperature = temperature;
        this.milk = milk;
        this.addOns = new ArrayList<>();
    }

    // Getters and setters
    public Size getSize() {
        return size;
    }

    public void setSize(Size size) {
        this.size = size;
    }

    public Temperature getTemperature() {
        return temperature;
    }

    public void setTemperature(Temperature temperature) {
        this.temperature = temperature;
    }

    public MilkType getMilk() {
        return milk;
    }

    public void setMilk(MilkType milk) {
        this.milk = milk;
    }

    public List<AddOn> getAddOns() {
        return List.copyOf(addOns);
    }

    public void addAddOn(AddOn addOn) {
        // Prevent null objects from entering add-ons list
        if (addOn == null) {
            throw new IllegalArgumentException("Add-on cannot be null");
        }

        addOns.add(addOn);
    }

    public void removeAddOn(AddOn addOn) {
        addOns.remove(addOn);
    }

    public double getAddOnTotal() {
        return addOns.stream()
                .mapToDouble(AddOn::getPrice)
                .sum();
    }
}