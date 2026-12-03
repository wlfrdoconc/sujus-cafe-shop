package com.pluralsight.ui;

import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.beverages.MilkType;
import com.pluralsight.enumerations.sandwiches.BreadType;
import org.junit.jupiter.api.Test;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class InputHelperTest {

    // Helper method to simulate customer input
    private InputHelper createInputHelper(String input) {

        // Initialize Scanner using simulated keyboard input
        Scanner scanner = new Scanner(input);

        return new InputHelper(scanner);
    }

    // Test retrieving String input
    @Test
    void testGetString() {

        // Arrange
        InputHelper helper = createInputHelper("Mocha\n");

        // Act
        String result = helper.getString("Enter beverage: ");

        // Assert
        assertEquals("Mocha", result);
    }

    // Test removing unnecessary whitespace
    @Test
    void testTrimString() {

        // Arrange
        InputHelper helper = createInputHelper("  Mocha  \n");

        // Act
        String result = helper.getString("Enter beverage: ");

        // Assert
        assertEquals("Mocha", result);
    }

    // Test retrieving valid integer input
    @Test
    void testGetInt() {

        // Arrange
        InputHelper helper = createInputHelper("5\n");

        // Act
        int result = helper.getInt("Enter number: ");

        // Assert
        assertEquals(5, result);
    }

    // Test retrying after invalid integer input
    @Test
    void testInvalidIntegerInput() {

        // Arrange
        InputHelper helper = createInputHelper("hello\n5\n");

        // Act
        int result = helper.getInt("Enter number: ");

        // Assert
        assertEquals(5, result);
    }

    // Test retrying after decimal input
    @Test
    void testDecimalInput() {

        // Arrange
        InputHelper helper = createInputHelper("2.5\n3\n");

        // Act
        int result = helper.getInt("Enter number: ");

        // Assert
        assertEquals(3, result);
    }

    // Test retrieving an integer within a valid range
    @Test
    void testGetIntInRange() {

        // Arrange
        InputHelper helper = createInputHelper("2\n");

        // Act
        int result = helper.getIntInRange("Select option: ", 1, 3);

        // Assert
        assertEquals(2, result);
    }

    // Test input below the minimum allowed value
    @Test
    void testInputBelowRange() {

        // Arrange
        InputHelper helper = createInputHelper("0\n2\n");

        // Act
        int result = helper.getIntInRange("Select option: ", 1, 3);

        // Assert
        assertEquals(2, result);
    }

    // Test input above the maximum allowed value
    @Test
    void testInputAboveRange() {

        // Arrange
        InputHelper helper = createInputHelper("10\n3\n");

        // Act
        int result = helper.getIntInRange("Select option: ", 1, 3);

        // Assert
        assertEquals(3, result);
    }

    // Test minimum boundary value
    @Test
    void testMinimumBoundary() {

        // Arrange
        InputHelper helper = createInputHelper("1\n");

        // Act
        int result = helper.getIntInRange("Select option: ", 1, 3);

        // Assert
        assertEquals(1, result);
    }

    // Test maximum boundary value
    @Test
    void testMaximumBoundary() {

        // Arrange
        InputHelper helper = createInputHelper("3\n");

        // Act
        int result = helper.getIntInRange("Select option: ", 1, 3);

        // Assert
        assertEquals(3, result);
    }

    // Test an invalid numeric range
    @Test
    void testInvalidRange() {

        // Arrange
        InputHelper helper = createInputHelper("2\n");

        // Act and Assert
        assertThrows(IllegalArgumentException.class,
                () -> helper.getIntInRange("Select option: ", 5, 1));
    }

    // Test abbreviated yes confirmation
    @Test
    void testYesConfirmation() {

        // Arrange
        InputHelper helper = createInputHelper("Y\n");

        // Act
        boolean result = helper.getYesNo("Confirm order?");

        // Assert
        assertTrue(result);
    }

    // Test abbreviated no confirmation
    @Test
    void testNoConfirmation() {

        // Arrange
        InputHelper helper = createInputHelper("N\n");

        // Act
        boolean result = helper.getYesNo("Confirm order?");

        // Assert
        assertFalse(result);
    }

    // Test case-insensitive yes confirmation
    @Test
    void testFullYesConfirmation() {

        // Arrange
        InputHelper helper = createInputHelper("yes\n");

        // Act
        boolean result = helper.getYesNo("Confirm order?");

        // Assert
        assertTrue(result);
    }

    // Test case-insensitive no confirmation
    @Test
    void testFullNoConfirmation() {

        // Arrange
        InputHelper helper = createInputHelper("no\n");

        // Act
        boolean result = helper.getYesNo("Confirm order?");

        // Assert
        assertFalse(result);
    }

    // Test retrying after invalid confirmation input
    @Test
    void testInvalidConfirmation() {

        // Arrange
        InputHelper helper = createInputHelper("maybe\nY\n");

        // Act
        boolean result = helper.getYesNo("Confirm order?");

        // Assert
        assertTrue(result);
    }

    // Test generic size selection
    @Test
    void testSelectSize() {

        // Arrange
        InputHelper helper = createInputHelper("2\n");

        // Act
        Size result = helper.selectEnum(
                "Select size: ", Size.values()
        );

        // Assert
        assertEquals(Size.MEDIUM, result);
    }

    // Test generic milk selection
    @Test
    void testSelectMilkType() {

        // Arrange
        InputHelper helper = createInputHelper("1\n");

        // Act
        MilkType result = helper.selectEnum(
                "Select milk: ", MilkType.values()
        );

        // Assert
        assertEquals(MilkType.WHOLE, result);
    }

    // Test generic bread selection
    @Test
    void testSelectBreadType() {

        // Arrange
        InputHelper helper = createInputHelper("3\n");

        // Act
        BreadType result = helper.selectEnum(
                "Select bread: ", BreadType.values()
        );

        // Assert
        assertEquals(BreadType.SOURDOUGH, result);
    }

    // Test retrying after invalid enum selections
    @Test
    void testInvalidEnumSelection() {

        // Arrange
        InputHelper helper = createInputHelper("hello\n9\n2\n");

        // Act
        Size result = helper.selectEnum(
                "Select size: ", Size.values()
        );

        // Assert
        assertEquals(Size.MEDIUM, result);
    }

    // Test selecting from filtered enum options
    @Test
    void testFilteredEnumOptions() {

        // Arrange
        InputHelper helper = createInputHelper("2\n");

        Size[] availableSizes = {Size.SMALL, Size.LARGE};

        // Act
        Size result = helper.selectEnum(
                "Select size: ", availableSizes
        );

        // Assert
        assertEquals(Size.LARGE, result);
    }

    // Test an empty enumeration array
    @Test
    void testEmptyEnumOptions() {

        // Arrange
        InputHelper helper = createInputHelper("");
        Size[] options = {};

        // Act and Assert
        assertThrows(IllegalArgumentException.class,
                () -> helper.selectEnum("Select size: ", options));
    }

    // Test null enumeration options
    @Test
    void testNullEnumOptions() {

        // Arrange
        InputHelper helper = createInputHelper("");

        // Act and Assert
        assertThrows(IllegalArgumentException.class,
                () -> helper.selectEnum("Select size: ", (Size[]) null));
    }

    // Test reusing the same InputHelper for multiple selections
    @Test
    void testMultipleInputs() {

        // Arrange
        InputHelper helper = createInputHelper("Mocha\n2\nY\n");

        // Act
        String name = helper.getString("Enter beverage: ");
        int quantity = helper.getInt("Enter quantity: ");
        boolean confirmed = helper.getYesNo("Confirm order?");

        // Assert
        assertEquals("Mocha", name);
        assertEquals(2, quantity);
        assertTrue(confirmed);
    }
}