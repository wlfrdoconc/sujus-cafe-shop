package com.pluralsight.ui.screens;

import com.pluralsight.services.OrderManager;
import com.pluralsight.ui.DisplayHelper;
import com.pluralsight.ui.InputHelper;
import com.pluralsight.ui.Screen;

public class HomeScreen implements Screen {

    // Instance variables
    private final InputHelper inputHelper;
    private final OrderManager orderManager;
    private final OrderScreen orderScreen;
    private final OrderHistoryScreen orderHistoryScreen;

    // Constructor
    public HomeScreen(InputHelper inputHelper,
                      OrderManager orderManager,
                      OrderScreen orderScreen,
                      OrderHistoryScreen orderHistoryScreen) {

        this.inputHelper = inputHelper;
        this.orderManager = orderManager;
        this.orderScreen = orderScreen;
        this.orderHistoryScreen = orderHistoryScreen;
    }


    // Override Screen's displayScreen method
    @Override
    public void displayScreen() {

        boolean running = true;

        while (running) {

            DisplayHelper.displayLoading("Loading...");

            DisplayHelper.displayCoffeeArt();
            DisplayHelper.displayHeader("Suju's Cafe Shop");
            DisplayHelper.displayCentered("Established 1992", 48);
            DisplayHelper.displayDecorativeDivider();

            System.out.println("\nWhat would you like to do?\n");

            DisplayHelper.displayMenuOption(1, "☕ New Order");
            DisplayHelper.displayMenuOption(2, "📋 View Order History");
            DisplayHelper.displayMenuOption(0, "👋 Exit");

            DisplayHelper.displayDivider();

            int choice = inputHelper.getIntInRange(
                    "> Enter choice (0-2): ", 0, 2
            );

            switch (choice) {

                case 1:
                    DisplayHelper.displayLoading("☕ Loading new order...");

                    orderManager.createOrder();

                    DisplayHelper.displaySuccess(
                            "New order created successfully!"
                    );

                    orderScreen.displayScreen();
                    break;

                case 2:
                    DisplayHelper.displayLoading("📋 Loading order history...");

                    orderHistoryScreen.displayScreen();
                    break;

                case 0:
                    DisplayHelper.displayLoading("Closing Suju's Cafe Shop...");

                    DisplayHelper.displayDivider();

                    DisplayHelper.displayCentered(
                            "Thank you for visiting Suju's Cafe Shop!", 48
                    );

                    DisplayHelper.displayDivider();

                    running = false;
                    break;
            }
        }
    }
}