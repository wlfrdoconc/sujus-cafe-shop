package com.pluralsight.ui.screens;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class HomeScreenTest {

    private HomeScreen homeScreen;
    private ByteArrayOutputStream output;
    private PrintStream originalOut;

    @BeforeEach
    void setUp() {
        homeScreen = new HomeScreen();
        output = new ByteArrayOutputStream();
        originalOut = System.out;
        System.setOut(new PrintStream(output));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void testDisplayCafeName() {
        homeScreen.display();

        assertTrue(output.toString().contains("SUJU'S CAFE SHOP"));
    }

    @Test
    void testDisplayNewOrderOption() {
        homeScreen.display();

        assertTrue(output.toString().contains("1) New Order"));
    }

    @Test
    void testDisplayExitOption() {
        homeScreen.display();

        assertTrue(output.toString().contains("0) Exit"));
    }
}