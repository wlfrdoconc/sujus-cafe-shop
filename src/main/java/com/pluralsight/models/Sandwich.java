package com.pluralsight.models;

import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.sandwhiches.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Sandwich extends MenuItem {

    // Instance variables
    private Size size;
    private BreadType bread;
    private boolean toasted;
    private IncludedSideType includedSide;
    private final List<Topping> toppings;

    // 2. Constructor
    // Pass the required parameters
    public Sandwich(String name, Size size, BreadType bread,
                    boolean toasted, IncludedSideType includedSide) {

        // Call the superclass constructor of name using super()
        super(name);

        // Initialize the instance variables
        this.size = size;
        this.bread = bread;
        this.toasted = toasted;
        this.includedSide = includedSide;

        // Initialize toppings as an empty ArrayList
        this.toppings = new ArrayList<>();
    }


    // 3. Getters and setters
    // Get and set size
    public Size getSize() {
        return size;
    }

    public void setSize(Size size) {
        this.size = size;
    }

    // Get and set bread
    public BreadType getBread() {
        return bread;
    }

    public void setBread(BreadType bread) {
        this.bread = bread;
    }

    // Get and set toasted
    public boolean isToasted() {
        return toasted;
    }

    public void setToasted(boolean toasted) {
        this.toasted = toasted;
    }

    // Get and set includedSide
    public IncludedSideType getIncludedSide() {
        return includedSide;
    }

    public void setIncludedSide(IncludedSideType includedSide) {
        this.includedSide = includedSide;
    }

    // Return a defensive copy of the toppings list.
    public List<Topping> getToppings() {
        return List.copyOf(toppings);
    }

    // 4. Topping management
    // Create addTopping() to add a topping.
    public void addTopping(Topping topping) {
        // Prevent null objects from entering add-ons list
        if (topping == null) {
            throw new IllegalArgumentException("Topping cannot be null");
        }

        toppings.add(topping);
    }

    // Create removeTopping() to remove a topping.
    public void removeTopping(Topping topping) {
        toppings.remove(topping);
    }

    // 5. Base price calculation
    // Create getBasePrice()
    public double getBasePrice() {
        // Use a switch expression to determine the price by size.
        return switch (size) {
            case SMALL -> 5.50;
            case MEDIUM -> 9.75;
            case LARGE -> 13.00;
        };
    }

    // 6. Topping price calculation
    // Create getToppingTotal()
    public double getToppingTotal() {
        // Use Java Streams to extract and sum topping prices
        return toppings.stream()
                .mapToDouble(Topping::getPrice)
                .sum();
    }

    // 7. Override getPrice()
    @Override
    public double getPrice() {
        // Return the base price plus the total topping price.
        // Included sides should not increase the price.
        return getBasePrice() + getToppingTotal();
    }

    // 8. Override getDescription()
    @Override
    public String getDescription() {

        String toppingDescription = toppings.stream()
                .map(Topping::getName)
                .collect(Collectors.joining(", "));

        // Include sandwich size
        return getSize() + " Sandwich"
                + "\nBread: " + getBread().getName() // Include bread type
                + "\nToasted: " + (isToasted() ? "Yes" : "No") // Indicate whether the sandwich is toasted
                + "\nToppings: " + toppingDescription // Include selected toppings
                + "\nIncluded Side: " + getIncludedSide().getName(); // Include the selected side
    }

}