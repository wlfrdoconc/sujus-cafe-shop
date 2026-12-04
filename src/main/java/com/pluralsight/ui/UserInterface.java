package com.pluralsight.ui;

import com.pluralsight.services.OrderManager;
import com.pluralsight.services.BeverageCustomizer;
import com.pluralsight.services.SandwichCustomizer;
import com.pluralsight.receipts.ReceiptFormatter;
import com.pluralsight.receipts.ReceiptWriter;
import com.pluralsight.ui.screens.*;

import java.util.Scanner;

// Class responsible for initializing and coordinating the user interface
public class UserInterface {

    // Shared application dependencies
    private final InputHelper inputHelper;
    private final OrderManager orderManager;
    private final BeverageCustomizer beverageCustomizer;
    private final SandwichCustomizer sandwichCustomizer;

    // Default constructor
    public UserInterface() {
        this(new Scanner(System.in));
    }

    // Constructor supporting simulated customer input
    public UserInterface(Scanner scanner) {

        // Initialize shared input handling
        this.inputHelper = new InputHelper(scanner);

        // Initialize application services
        this.orderManager = new OrderManager();
        this.beverageCustomizer = new BeverageCustomizer();
        this.sandwichCustomizer = new SandwichCustomizer();
    }

    // Method to launch the application
    public void run() {

        // Initialize beverage screen
        BeverageScreen beverageScreen = new BeverageScreen(
                inputHelper,
                beverageCustomizer,
                orderManager
        );

        // Initialize sandwich screen
        SandwichScreen sandwichScreen = new SandwichScreen(
                inputHelper,
                sandwichCustomizer,
                orderManager
        );

        // Initialize side screen
        SideScreen sideScreen = new SideScreen(
                inputHelper,
                orderManager
        );

        // Initialize checkout screen
        CheckoutScreen checkoutScreen = new CheckoutScreen(
                inputHelper,
                orderManager,
                new ReceiptFormatter(),
                new ReceiptWriter()
        );

        // Initialize order screen
        OrderScreen orderScreen = new OrderScreen(
                inputHelper,
                orderManager,
                beverageScreen,
                sandwichScreen,
                sideScreen,
                checkoutScreen
        );

        // Initialize home screen
        HomeScreen homeScreen = new HomeScreen(
                inputHelper,
                orderManager,
                orderScreen
        );

        // Launch the application
        homeScreen.displayScreen();
    }

    // Method to display a horizontal separator
    public static void printSeparator() {
        System.out.println("========================================");
    }

    // Method to display a formatted screen title
    public static void printTitle(String title) {
        printSeparator();
        System.out.println(title);
        printSeparator();
    }
}