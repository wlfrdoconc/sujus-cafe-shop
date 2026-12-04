package com.pluralsight.ui.screens;

import com.pluralsight.services.OrderManager;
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

            System.out.println("\n===== SUJU'S CAFE SHOP =====");
            System.out.println("1) New Order");
            System.out.println("2) View Order History");
            System.out.println("0) Exit");
            System.out.println("============================");

            int choice = inputHelper.getIntInRange(
                    "Select an option: ", 0, 2
            );

            switch (choice) {

                case 1:
                    orderManager.createOrder();
                    System.out.println("New order created successfully!");
                    orderScreen.displayScreen();
                    break;

                case 2:
                    orderHistoryScreen.displayScreen();
                    break;

                case 0:
                    running = false;
                    System.out.println(
                            "Thank you for visiting Suju's Cafe Shop!"
                    );
                    break;
            }
        }
    }
}