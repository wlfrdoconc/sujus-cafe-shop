package com.pluralsight.ui.screens;

import com.pluralsight.ui.Screen;

// Need to refactor

public class BeverageScreen implements Screen {

    // Display available beverage options
    @Override
    public void displayScreen() {
        System.out.println("\n========== NEW BEVERAGE ==========");
        System.out.println("1) Add Coffee");
        System.out.println("2) Add Tea");
        System.out.println("3) Add Smoothie");
        System.out.println("0) Go Back");
        System.out.println("==================================");
    }

}
