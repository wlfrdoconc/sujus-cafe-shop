package com.pluralsight.ui;

import com.pluralsight.services.OrderManager;
import com.pluralsight.services.BeverageCustomizer;
import com.pluralsight.services.SandwichCustomizer;
import com.pluralsight.ui.screens.*;

import java.util.Scanner;

// Class responsible for initializing and coordinating the user interface
public class UserInterface {

    // Shared application dependencies
    private final Scanner scanner;
    private final InputHelper inputHelper;
    private final OrderManager orderManager;
    private final BeverageCustomizer beverageCustomizer;
    private final SandwichCustomizer sandwichCustomizer;

    // Constructor
    public UserInterface() {

        // Initialize shared input handling
        this.scanner = new Scanner(System.in);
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
        SideScreen sideScreen =  new SideScreen(inputHelper, orderManager);

        // Initialize order screen
        OrderScreen orderScreen = new OrderScreen(
                inputHelper,
                orderManager,
                beverageScreen,
                sandwichScreen,
                sideScreen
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