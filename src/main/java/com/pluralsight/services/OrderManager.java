package com.pluralsight.services;

import com.pluralsight.models.MenuItem;
import com.pluralsight.models.Order;
import com.pluralsight.receipts.ReceiptWriter;

import java.io.IOException;

public class OrderManager {

    // Instance variables
    private Order currentOrder;
    private final ReceiptWriter receiptWriter;

    // Default constructor
    public OrderManager() {
        this(new ReceiptWriter());
    }

    // Constructor supporting a custom receipt writer for testing
    public OrderManager(ReceiptWriter receiptWriter) {
        this.currentOrder = null;
        this.receiptWriter = receiptWriter;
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

    // Method to complete the current order and generate a receipt
    public Order checkout() throws IOException {

        // Ensure an active order exists
        validateActiveOrder();

        // Prevent checkout of an empty order
        if (currentOrder.getItems().isEmpty()) {
            throw new IllegalStateException("Cannot checkout an empty order");
        }

        // Preserve the completed order
        Order completedOrder = currentOrder;

        // Generate and save the customer receipt
        receiptWriter.writeReceipt(completedOrder);

        // Clear the active order only after saving the receipt
        currentOrder = null;

        // Return the completed order
        return completedOrder;
    }

    // Helper method to validate an active order
    private void validateActiveOrder() {
        if (!hasActiveOrder()) {
            throw new IllegalStateException("No active order exists");
        }
    }
}