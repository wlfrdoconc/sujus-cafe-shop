package com.pluralsight.models;

// We set MenuItem to be an abstract class to make specific items
public abstract class MenuItem {
    private String name;

    // Constructor
    public MenuItem(String name) {
        this.name = name;
    }

    // Getter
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
