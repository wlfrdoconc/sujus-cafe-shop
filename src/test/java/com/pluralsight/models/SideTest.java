package com.pluralsight.models;

import com.pluralsight.enumerations.sandwhiches.SideType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SideTest {

    // Test Chef's Salad pricing
    @Test
    void testChefSaladPrice() {

        // Arrange
        Side side = new Side(SideType.CHEF_SALAD);
        double expectedResult = 9.50;

        // Act
        double result = side.getPrice();

        // Assert
        assertEquals(expectedResult, result, 0.001);
    }

    // Test Caesar Salad pricing
    @Test
    void testCaesarSaladPrice() {

        // Arrange
        Side side = new Side(SideType.CAESAR_SALAD);
        double expectedResult = 8.50;

        // Act
        double result = side.getPrice();

        // Assert
        assertEquals(expectedResult, result, 0.001);
    }

    // Test Chicken Caesar Salad pricing
    @Test
    void testChickenCaesarSaladPrice() {

        // Arrange
        Side side = new Side(SideType.CHICKEN_CAESAR_SALAD);
        double expectedResult = 9.50;

        // Act
        double result = side.getPrice();

        // Assert
        assertEquals(expectedResult, result, 0.001);
    }

    // Test side description
    @Test
    void testDescription() {

        // Arrange
        Side side = new Side(SideType.CAESAR_SALAD);
        String expectedResult = "Caesar Salad";

        // Act
        String result = side.getDescription();

        // Assert
        assertEquals(expectedResult, result);
    }
}
