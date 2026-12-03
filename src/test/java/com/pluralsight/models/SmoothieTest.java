package com.pluralsight.models;

import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.beverages.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SmoothieTest {

    // Test small smoothie pricing
    @Test
    void testSmallSmoothiePrice() {

        // Arrange
        Smoothie smoothie = new Smoothie(
                SmoothieType.MANGO_MANIA,
                Size.SMALL,
                MilkType.WHOLE
        );

        double expectedResult = 6.90;

        // Act
        double result = smoothie.getPrice();

        // Assert
        assertEquals(expectedResult, result, 0.001);
    }

    // Test large smoothie pricing
    @Test
    void testLargeSmoothiePrice() {

        // Arrange
        Smoothie smoothie = new Smoothie(
                SmoothieType.MANGO_MANIA,
                Size.LARGE,
                MilkType.WHOLE
        );

        double expectedResult = 7.50;

        // Act
        double result = smoothie.getPrice();

        // Assert
        assertEquals(expectedResult, result, 0.001);
    }

    // Test blended temperature
    @Test
    void testBlendedTemperature() {

        // Arrange
        Smoothie smoothie = new Smoothie(
                SmoothieType.MANGO_MANIA,
                Size.LARGE,
                MilkType.WHOLE
        );

        // Act
        Temperature result = smoothie.getTemperature();

        // Assert
        assertEquals(Temperature.BLENDED, result);
    }

    // Test invalid medium size
    @Test
    void testInvalidSize() {

        // Act and Assert
        assertThrows(IllegalArgumentException.class, () -> {

            Smoothie smoothie = new Smoothie(
                    SmoothieType.MANGO_MANIA,
                    Size.MEDIUM,
                    MilkType.WHOLE
            );

            smoothie.getPrice();
        });
    }

    // Test Streams-based add-on calculation
    @Test
    void testAddOnTotal() {

        // Arrange
        Smoothie smoothie = new Smoothie(
                SmoothieType.MANGO_MANIA,
                Size.LARGE,
                MilkType.WHOLE
        );

        double expectedAddOnTotal = 2.30;
        double expectedFinalPrice = 9.80;

        // Act
        smoothie.addAddOn(new AddOn(AddOnType.ESPRESSO_SHOT, 2));
        smoothie.addAddOn(new AddOn(AddOnType.VANILLA_SYRUP, 1));

        double addOnTotal = smoothie.getAddOnTotal();
        double finalPrice = smoothie.getPrice();

        // Assert
        assertEquals(expectedAddOnTotal, addOnTotal, 0.001);
        assertEquals(expectedFinalPrice, finalPrice, 0.001);
    }
}