package com.pluralsight.models;

import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.beverages.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CoffeeTest {

    // Test base coffee price
    @Test
    void testCoffeePrice() {

        // Arrange
        Coffee coffee = new Coffee(
                CoffeeType.MOCHA,
                Size.MEDIUM,
                Temperature.HOT,
                MilkType.WHOLE,
                false
        );

        double expectedResult = 5.10;

        // Act
        double result = coffee.getPrice();

        // Assert
        assertEquals(expectedResult, result, 0.001);
    }

    // Test decaf customization
    @Test
    void testDecafCoffee() {

        // Arrange
        Coffee coffee = new Coffee(
                CoffeeType.MOCHA,
                Size.MEDIUM,
                Temperature.HOT,
                MilkType.WHOLE,
                false
        );

        // Act
        coffee.setDecaf(true);

        String result = coffee.getDescription();

        // Assert
        assertTrue(coffee.isDecaf());
        assertTrue(result.contains("Decaf"));
        assertEquals(5.10, coffee.getPrice(), 0.001);
    }

    // Test Streams-based add-on calculation
    @Test
    void testAddOnTotal() {

        // Arrange
        Coffee coffee = new Coffee(
                CoffeeType.MOCHA,
                Size.MEDIUM,
                Temperature.HOT,
                MilkType.WHOLE,
                false
        );

        double expectedAddOnTotal = 2.30;
        double expectedFinalPrice = 7.40;

        // Act
        coffee.addAddOn(new AddOn(AddOnType.ESPRESSO_SHOT, 2));
        coffee.addAddOn(new AddOn(AddOnType.VANILLA_SYRUP, 1));

        double addOnTotal = coffee.getAddOnTotal();
        double finalPrice = coffee.getPrice();

        // Assert
        assertEquals(expectedAddOnTotal, addOnTotal, 0.001);
        assertEquals(expectedFinalPrice, finalPrice, 0.001);
    }

    // Test removing an add-on
    @Test
    void testRemoveAddOn() {

        // Arrange
        Coffee coffee = new Coffee(
                CoffeeType.MOCHA,
                Size.MEDIUM,
                Temperature.HOT,
                MilkType.WHOLE,
                false
        );

        AddOn addOn = new AddOn(AddOnType.ESPRESSO_SHOT, 2);
        coffee.addAddOn(addOn);

        // Act
        coffee.removeAddOn(addOn);

        double addOnTotal = coffee.getAddOnTotal();
        double finalPrice = coffee.getPrice();

        // Assert
        assertEquals(0.00, addOnTotal, 0.001);
        assertEquals(5.10, finalPrice, 0.001);
    }
}