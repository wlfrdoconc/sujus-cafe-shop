package com.pluralsight.services;

import com.pluralsight.models.MenuItem;
import com.pluralsight.models.Order;

public class OrderManager {

    // Instance variables
    private Order currentOrder;

    // Constructor
    public OrderManager() {
        this.currentOrder = null;
    }

    // Method to create a new order
    public void createOrder() {
        if (hasActiveOrder()) {
            throw new IllegalStateException("An order is already active");
        }

        currentOrder = new Order();
    }

    // Method to retrieve the current order
    public Order getCurrentOrder() {
        return currentOrder;
    }

    // Method to check if an order is active
    public boolean hasActiveOrder() {
        return currentOrder != null;
    }

    // Method to add an item to the current order
    public void addItem(MenuItem item) {
        validateActiveOrder();
        currentOrder.addItem(item);
    }

    // Method to remove an item from the current order
    public void removeItem(MenuItem item) {
        validateActiveOrder();
        currentOrder.removeItem(item);
    }

    // Method to cancel the current order
    public void cancelOrder() {
        validateActiveOrder();
        currentOrder = null;
    }

    // Method to complete the current order
    public Order checkout() {
        validateActiveOrder();

        if (currentOrder.getItems().isEmpty()) {
            throw new IllegalStateException("Cannot checkout an empty order");
        }

        Order completedOrder = currentOrder;
        currentOrder = null;

        return completedOrder;
    }

    // Helper method to validate an active order
    private void validateActiveOrder() {
        if (!hasActiveOrder()) {
            throw new IllegalStateException("No active order exists");
        }
    }
}