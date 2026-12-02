package com.pluralsight.models;

// We set MenuItem to be an abstract class to make specific items
public abstract class MenuItem {

    // Initialize variable
    private String name;

    // Constructor
    public MenuItem(String name) {
        this.name = name;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Methods
    public abstract double getPrice();

    public abstract String getDescription();
}
