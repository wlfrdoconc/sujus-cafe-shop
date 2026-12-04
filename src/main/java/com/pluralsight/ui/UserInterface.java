package com.pluralsight.ui;

import com.pluralsight.receipts.ReceiptFormatter;
import com.pluralsight.receipts.ReceiptWriter;
import com.pluralsight.receipts.ReceiptReader;
import com.pluralsight.services.BeverageCustomizer;
import com.pluralsight.services.SandwichCustomizer;
import com.pluralsight.services.OrderManager;
import com.pluralsight.ui.screens.*;

import java.util.Scanner;

public class UserInterface {

    // Instance variables
    private final InputHelper inputHelper;
    private final OrderManager orderManager;
    private final BeverageCustomizer beverageCustomizer;
    private final SandwichCustomizer sandwichCustomizer;

    // Default constructor
    public UserInterface() {
        this(new Scanner(System.in));
    }

    // Constructor
    public UserInterface(Scanner scanner) {

        this.inputHelper = new InputHelper(scanner);
        this.orderManager = new OrderManager();
        this.beverageCustomizer = new BeverageCustomizer();
        this.sandwichCustomizer = new SandwichCustomizer();
    }

    // Method to run the application
    public void run() {

        ReceiptFormatter receiptFormatter = new ReceiptFormatter();
        ReceiptWriter receiptWriter = new ReceiptWriter();
        ReceiptReader receiptReader = new ReceiptReader();

        BeverageScreen beverageScreen = new BeverageScreen(
                inputHelper,
                beverageCustomizer,
                orderManager
        );

        SandwichScreen sandwichScreen = new SandwichScreen(
                inputHelper,
                sandwichCustomizer,
                orderManager
        );

        SideScreen sideScreen = new SideScreen(
                inputHelper,
                orderManager
        );

        CheckoutScreen checkoutScreen = new CheckoutScreen(
                inputHelper,
                orderManager,
                receiptFormatter,
                receiptWriter
        );

        OrderScreen orderScreen = new OrderScreen(
                inputHelper,
                orderManager,
                beverageScreen,
                sandwichScreen,
                sideScreen,
                checkoutScreen
        );

        OrderHistoryScreen orderHistoryScreen = new OrderHistoryScreen(
                inputHelper,
                receiptReader
        );

        HomeScreen homeScreen = new HomeScreen(
                inputHelper,
                orderManager,
                orderScreen,
                orderHistoryScreen
        );

        homeScreen.displayScreen();
    }
}