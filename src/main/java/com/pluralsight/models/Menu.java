package com.pluralsight.models;

import java.util.ArrayList;
import java.util.List;

// Reusable generic menu for managing different product types
public class Menu<T extends MenuItem> {

    // Instance variables
    private final List<T> items;

    // Constructor
    public Menu() {
        this.items = new ArrayList<>();
    }

    // Method to add menu items
    public void addItem(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Menu item cannot be null");
        }

        items.add(item);
    }

    // Method to retrieve menu items
    public List<T> getItems() {
        return List.copyOf(items);
    }

    // Method to find menu item by name using Java Streams
    public T findByName(String name) {
        return items.stream()
                .filter(item -> item.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }
}