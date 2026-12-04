package com.pluralsight.ui.screens;

import com.pluralsight.receipts.ReceiptFormatter;
import com.pluralsight.receipts.ReceiptWriter;
import com.pluralsight.services.OrderManager;
import com.pluralsight.ui.DisplayHelper;
import com.pluralsight.ui.InputHelper;
import com.pluralsight.ui.Screen;

import java.io.IOException;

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

    @Override
    public void displayScreen() {

        var order = orderManager.getCurrentOrder();

        if (order == null || order.getItems().isEmpty()) {

            DisplayHelper.displayError("Your order is empty.");
            return;
        }

        DisplayHelper.displayCoffeeArt();
        DisplayHelper.displayHeader("Order Summary");

        System.out.println(
                receiptFormatter.formatReceipt(order)
        );

        DisplayHelper.displayBoxedHeader("Checkout");

        DisplayHelper.displayBoxedOption(
                1, "Confirm Order");

        DisplayHelper.displayBoxedOption(
                2, "Return to Order");

        DisplayHelper.displayBoxedOption(
                0, "Cancel Order");

        DisplayHelper.displayBoxedDivider();

        int choice = inputHelper.getIntInRange(
                "> Enter choice (0-2): ", 0, 2
        );

        switch (choice) {

            case 1:
                confirmOrder();
                break;

            case 2:
                DisplayHelper.displayLoading(
                        "Returning to order..."
                );
                break;

            case 0:
                DisplayHelper.displayLoading(
                        "Cancelling order..."
                );

                orderManager.cancelOrder();

                DisplayHelper.displaySuccess(
                        "Order cancelled."
                );
                break;
        }
    }

    // Complete checkout and save receipt
    private void confirmOrder() {

        DisplayHelper.displayLoading(
                "🧾 Processing your order..."
        );

        try {

            var order = orderManager.getCurrentOrder();

            receiptWriter.writeReceipt(order);

            orderManager.checkout();

            DisplayHelper.displayCoffeeArt();

            DisplayHelper.displayHeader(
                    "Order Complete"
            );

            DisplayHelper.displaySuccess(
                    "Order completed successfully!"
            );

            System.out.println(
                    "Receipt saved successfully."
            );

            System.out.println();

            DisplayHelper.displayDecorativeDivider();

            DisplayHelper.displayCentered(
                    "Thank you for visiting Suju's!", 48
            );

            DisplayHelper.displayCentered(
                    "We hope to see you again!", 48
            );

            DisplayHelper.displayDecorativeDivider();

            inputHelper.getString(
                    "\n> Press ENTER to return to Home..."
            );

        } catch (IOException e) {

            DisplayHelper.displayError(
                    "Unable to save receipt: " + e.getMessage()
            );
        }
    }
}