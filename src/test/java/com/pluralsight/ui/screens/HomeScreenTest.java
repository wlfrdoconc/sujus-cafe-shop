package com.pluralsight.ui.screens;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class HomeScreenTest {

    // Declare test objects
    private HomeScreen homeScreen;
    private ByteArrayOutputStream output;
    private PrintStream originalOut;

    // Initialize objects before each test
    @BeforeEach
    void setUp() {
        homeScreen = new HomeScreen();
        output = new ByteArrayOutputStream();
        originalOut = System.out;
        System.setOut(new PrintStream(output));
    }

    // Restore original console output after each test
    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void testDisplayCafeName() {
        homeScreen.displayScreen();

        assertTrue(output.toString().contains("SUJU'S CAFE SHOP"));
    }

    @Test
    void testDisplayNewOrderOption() {
        homeScreen.displayScreen();

        assertTrue(output.toString().contains("1) New Order"));
    }

    @Test
    void testDisplayExitOption() {
        homeScreen.displayScreen();

        assertTrue(output.toString().contains("0) Exit"));
    }
}