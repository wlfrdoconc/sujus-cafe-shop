package com.pluralsight.ui.screens;

import com.pluralsight.ui.Screen;

// Need to refactor

public class HomeScreen implements Screen {

    // Overrides Screen's displayScreen method
    @Override
    public void displayScreen() {
        System.out.println("\n===== SUJU'S CAFE SHOP =====");
        System.out.println("1) New Order");
        System.out.println("0) Exit");
        System.out.println("============================");
    }
}