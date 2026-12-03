package com.pluralsight.ui;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class UserInterfaceTest {

    // Instance variables
    private UserInterface userInterface;
    private ByteArrayOutputStream outputStream;
    private PrintStream originalOutput;

    // Initialize the user interface before each test
    @BeforeEach
    void setUp() {

        userInterface = new UserInterface();

        // Preserve the original console output
        originalOutput = System.out;

        // Create a stream to capture console output
        outputStream = new ByteArrayOutputStream();

        // Redirect console output to the test stream
        System.setOut(new PrintStream(outputStream));
    }

    // Restore the original console output after each test
    @AfterEach
    void tearDown() {
        System.setOut(originalOutput);
    }

    // Test launching the application
    @Test
    void testRun() {

        // Act
        userInterface.run();

        // Retrieve the captured console output
        String result = outputStream.toString();

        // Assert
        assertTrue(result.contains("Welcome to Suju's Coffee & Tea!"));
    }

    // Test displaying a horizontal separator
    @Test
    void testPrintSeparator() {

        // Act
        UserInterface.printSeparator();

        String result = outputStream.toString();

        // Assert
        assertEquals(
                "========================================",
                result.strip()
        );
    }

    // Test displaying a formatted screen title
    @Test
    void testPrintTitle() {

        // Arrange
        String title = "HOME MENU";

        // Act
        UserInterface.printTitle(title);

        String result = outputStream.toString();

        // Assert
        String expectedResult = """
                ========================================
                HOME MENU
                ========================================
                """;

        assertEquals(expectedResult.strip(), result.strip());
    }
}