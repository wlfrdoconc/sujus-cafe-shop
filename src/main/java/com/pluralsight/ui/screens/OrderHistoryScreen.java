package com.pluralsight.ui.screens;

import com.pluralsight.receipts.ReceiptReader;
import com.pluralsight.ui.DisplayHelper;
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

    @Override
    public void displayScreen() {

        boolean running = true;

        while (running) {

            DisplayHelper.displayCoffeeArt();
            DisplayHelper.displayHeader("Order History");

            try {

                List<Path> receipts = receiptReader.getReceiptFiles();

                DisplayHelper.displayBoxedHeader("Previous Orders");

                if (receipts.isEmpty()) {

                    System.out.println("No previous orders found.");

                } else {

                    for (int i = 0; i < receipts.size(); i++) {

                        DisplayHelper.displayBoxedOption(
                                i + 1,
                                receipts.get(i)
                                        .getFileName()
                                        .toString()
                        );
                    }
                }

                DisplayHelper.displayBoxedOption(
                        0, "Return to Home"
                );

                DisplayHelper.displayBoxedDivider();

                System.out.printf(
                        "Total receipts: %d%n",
                        receipts.size()
                );

                DisplayHelper.displayDivider();

                int choice = inputHelper.getIntInRange(
                        "> Select a receipt: ",
                        0,
                        receipts.size()
                );

                if (choice == 0) {

                    DisplayHelper.displayLoading(
                            "Returning to home..."
                    );

                    running = false;

                } else {

                    Path selectedReceipt = receipts.get(choice - 1);

                    displayReceipt(selectedReceipt);
                }

            } catch (IOException e) {

                DisplayHelper.displayError(
                        "Unable to read receipts: " + e.getMessage()
                );

                running = false;
            }
        }
    }

    // Display selected receipt
    private void displayReceipt(Path selectedReceipt) throws IOException {

        DisplayHelper.displayLoading(
                "📋 Loading receipt..."
        );

        DisplayHelper.displayHeader("Receipt Details");

        System.out.println(
                receiptReader.readReceipt(selectedReceipt)
        );

        DisplayHelper.displayDecorativeDivider();

        inputHelper.getString(
                "\n> Press ENTER to continue..."
        );
    }
}