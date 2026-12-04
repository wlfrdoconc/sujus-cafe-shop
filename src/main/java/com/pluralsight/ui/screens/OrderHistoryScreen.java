package com.pluralsight.ui.screens;

import com.pluralsight.receipts.ReceiptReader;
import com.pluralsight.ui.InputHelper;
import com.pluralsight.ui.Screen;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class OrderHistoryScreen implements Screen {

    // Instance variables
    private final InputHelper inputHelper;
    private final ReceiptReader receiptReader;

    // Constructor
    public OrderHistoryScreen(InputHelper inputHelper,
                              ReceiptReader receiptReader) {

        this.inputHelper = inputHelper;
        this.receiptReader = receiptReader;
    }

    // Override Screen's displayScreen method
    @Override
    public void displayScreen() {

        System.out.println("\n========== ORDER HISTORY ==========");

        try {

            // Retrieve saved receipts
            List<Path> receipts = receiptReader.getReceiptFiles();

            // Handle empty order history
            if (receipts.isEmpty()) {

                System.out.println("No previous receipts found.");
                return;
            }

            // Display available receipts
            for (int i = 0; i < receipts.size(); i++) {

                System.out.println(
                        (i + 1) + ") " +
                                receipts.get(i).getFileName()
                );
            }

            System.out.println("0) Go Back");
            System.out.println("===================================");

            // Select a receipt
            int choice = inputHelper.getIntInRange(
                    "Select a receipt: ", 0, receipts.size()
            );

            if (choice == 0) {
                return;
            }

            // Retrieve selected receipt
            Path selectedReceipt = receipts.get(choice - 1);

            // Display receipt contents
            System.out.println("\n========== SAVED RECEIPT ==========");
            System.out.println(
                    receiptReader.readReceipt(selectedReceipt)
            );
            System.out.println("===================================");

        } catch (IOException e) {

            // Handle receipt retrieval errors
            System.out.println(
                    "Unable to retrieve receipt: " + e.getMessage()
            );
        }
    }
}