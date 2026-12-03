package com.pluralsight.receipts;

import com.pluralsight.models.Order;

import java.time.format.DateTimeFormatter;
import java.util.stream.Collectors;

// Responsible for formatting customer receipts
public class ReceiptFormatter {

    // Method to generate a formatted request
    public String formatReceipt(Order order) {

        // Validate the order
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null");
        }

        // Format the order date and time
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");

        String dateTime = order.getOrderDateTime().format(dateFormatter);

        // Format all purchased products using Java Streams
        String items = order.getItems().stream()
                .map(item -> String.format(
                        "%s%nPrice: $%.2f",
                        item.getDescription(),
                        item.getPrice()
                ))
                .collect(Collectors.joining("\n\n"));

        // Build and return the formatted receipt
        return String.format(
                """
                ========================================
                         SUJU'S COFFEE & TEA
                ========================================
                Date: %s

                ORDER DETAILS
                ----------------------------------------
                %s

                ----------------------------------------
                Subtotal: $%.2f
                Tax:      $%.2f
                Total:    $%.2f
                ========================================
                      Thank you for visiting!
                ========================================
                """,
                dateTime,
                items,
                order.getSubtotal(),
                order.getTax(),
                order.getTotal()
        );
    }

}
