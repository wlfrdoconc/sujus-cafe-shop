package com.pluralsight.models;

import com.pluralsight.enumerations.sandwhiches.ToppingType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ToppingTest {

    // Test regular topping pricing
    @Test
    void testRegularTopping() {

        // Arrange
        Topping topping = new Topping(ToppingType.LETTUCE, 1);
        double expectedResult = 0.00;

        // Act
        double result = topping.getPrice();

        // Assert
        assertEquals(expectedResult, result, 0.001);
    }

    // Test premium topping pricing
    @Test
    void testPremiumTopping() {

        // Arrange
        Topping topping = new Topping(ToppingType.EXTRA_BACON, 1);
        double expectedResult = 1.59;

        // Act
        double result = topping.getPrice();

        // Assert
        assertEquals(expectedResult, result, 0.001);
    }

    // Test multiple quantities
    @Test
    void testMultipleQuantities() {

        // Arrange
        Topping topping = new Topping(ToppingType.EXTRA_BACON, 2);
        double expectedResult = 3.18;

        // Act
        double result = topping.getPrice();

        // Assert
        assertEquals(expectedResult, result, 0.001);
    }

    // Test topping name
    @Test
    void testGetName() {

        // Arrange
        Topping topping = new Topping(ToppingType.EXTRA_CHEESE, 1);
        String expectedResult = "Extra Cheese";

        // Act
        String result = topping.getName();

        // Assert
        assertEquals(expectedResult, result);
    }

    // Test zero and negative quantities
    @Test
    void testInvalidQuantity() {

        // Act and Assert
        assertThrows(IllegalArgumentException.class,
                () -> new Topping(ToppingType.LETTUCE, 0));

        assertThrows(IllegalArgumentException.class,
                () -> new Topping(ToppingType.LETTUCE, -1));
    }

    // Test null topping type
    @Test
    void testNullType() {

        // Act and Assert
        assertThrows(IllegalArgumentException.class,
                () -> new Topping(null, 1));
    }
}
