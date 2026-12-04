package com.pluralsight.ui.screens;

import com.pluralsight.ui.Screen;

// Need to refactor

public class OrderScreen implements Screen {

    // Override Screen's displayScreen method
    @Override
    public void displayScreen() {
        System.out.println("\n========== NEW ORDER ==========");
        System.out.println("1) Add Beverage");
        System.out.println("2) Add Sandwich");
        System.out.println("3) Add Side");
        System.out.println("4) View Current Order");
        System.out.println("5) Checkout");
        System.out.println("0) Cancel Order");
        System.out.println("===============================");
    }
}