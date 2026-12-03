package com.pluralsight.models;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// For receipts
import java.time.LocalDateTime;

// Order class stores customer's selected products
// Calculates total of all the products
public class Order {

    // Instance variables
    private final List<MenuItem> items;
    private final LocalDateTime orderDateTime;

    // Constructor
    public Order() {
        this.items = new ArrayList<>();
        this.orderDateTime = LocalDateTime.now();
    }

    // Method to add an item to the order
    public void addItem(MenuItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Order item cannot be null");
        }

        items.add(item);
    }

    // Method to remove an item from the order
    public void removeItem(MenuItem item) {
        items.remove(item);
    }

    // Method to retrieve order items
    public List<MenuItem> getItems() {
        return List.copyOf(items);
    }

    // Method to retrieve the number of items
    public int getItemCount() {
        return items.size();
    }

    // Method to calculate the subtotal using Java Streams
    public double getSubtotal() {
        return items.stream()
                .mapToDouble(MenuItem::getPrice)
                .sum();
    }

    // Method to calculate sales tax
    public double getTax() {
        return getSubtotal() * 0.10;
    }

    // Method to calculate the final order total
    public double getTotal() {
        return getSubtotal() + getTax();
    }

    // Method to retrieve the order date and time to show on receipts
    public LocalDateTime getOrderDateTime() {
        return orderDateTime;
    }
}