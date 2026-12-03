package com.pluralsight.models;

import com.pluralsight.enumerations.beverages.AddOnType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AddOnTest {

    // Test single add-on pricing
    @Test
    void testSingleQuantity() {

        // Arrange
        AddOn addOn = new AddOn(AddOnType.ESPRESSO_SHOT, 1);
        double expectedResult = 0.75;

        // Act
        double result = addOn.getPrice();

        // Assert
        assertEquals(expectedResult, result, 0.001);
    }

    // Test multiple quantities
    @Test
    void testMultipleQuantities() {

        // Arrange
        AddOn addOn = new AddOn(AddOnType.ESPRESSO_SHOT, 2);
        double expectedResult = 1.50;

        // Act
        double result = addOn.getPrice();

        // Assert
        assertEquals(expectedResult, result, 0.001);
    }

    // Test add-on name
    @Test
    void testGetName() {

        // Arrange
        AddOn addOn = new AddOn(AddOnType.VANILLA_SYRUP, 1);
        String expectedResult = "Vanilla Syrup";

        // Act
        String result = addOn.getName();

        // Assert
        assertEquals(expectedResult, result);
    }

    // Test zero and negative quantities
    @Test
    void testInvalidQuantity() {

        // Act and Assert
        assertThrows(IllegalArgumentException.class,
                () -> new AddOn(AddOnType.ESPRESSO_SHOT, 0));

        assertThrows(IllegalArgumentException.class,
                () -> new AddOn(AddOnType.ESPRESSO_SHOT, -1));
    }

    // Test null add-on type
    @Test
    void testNullType() {

        // Act and Assert
        assertThrows(IllegalArgumentException.class,
                () -> new AddOn(null, 1));
    }
}