package com.pluralsight.ui.screens;

import com.pluralsight.models.Order;
import com.pluralsight.services.OrderManager;
import com.pluralsight.receipts.ReceiptFormatter;
import com.pluralsight.receipts.ReceiptWriter;
import com.pluralsight.ui.InputHelper;
import com.pluralsight.ui.Screen;

import java.io.IOException;
import java.nio.file.Path;

public class CheckoutScreen implements Screen {

    // Instance variables
    private final InputHelper inputHelper;
    private final OrderManager orderManager;
    private final ReceiptFormatter receiptFormatter;
    private final ReceiptWriter receiptWriter;

    // Constructor
    public CheckoutScreen(InputHelper inputHelper,
                          OrderManager orderManager,
                          ReceiptFormatter receiptFormatter,
                          ReceiptWriter receiptWriter) {

        this.inputHelper = inputHelper;
        this.orderManager = orderManager;
        this.receiptFormatter = receiptFormatter;
        this.receiptWriter = receiptWriter;
    }

    // Override Screen's displayScreen method
    @Override
    public void displayScreen() {

        System.out.println("\n========== CHECKOUT ==========");

        // Verify an active order exists
        if (!orderManager.hasActiveOrder()) {
            System.out.println("No active order.");
            return;
        }

        Order order = orderManager.getCurrentOrder();

        // Prevent checkout of an empty order
        if (order.getItems().isEmpty()) {
            System.out.println("Cannot checkout an empty order.");
            return;
        }

        // Display the complete order summary
        System.out.println(receiptFormatter.formatReceipt(order));

        // Confirm customer checkout
        if (!inputHelper.getYesNo("Confirm checkout?")) {

            orderManager.cancelOrder();

            System.out.println("Checkout cancelled.");
            return;
        }

        try {

            // Generate and save the customer receipt
            Path receiptPath = receiptWriter.writeReceipt(order);

            // Complete the current order
            orderManager.checkout();

            System.out.println("Checkout completed successfully!");
            System.out.println("Receipt saved to: " + receiptPath);
            System.out.println("Thank you for visiting Suju's!");

        } catch (IOException e) {

            // Handle receipt generation errors
            System.out.println("Unable to save receipt.");
            System.out.println("Please try again.");
        }
    }
}