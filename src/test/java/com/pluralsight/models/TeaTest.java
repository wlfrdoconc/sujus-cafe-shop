package com.pluralsight.models;

import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.beverages.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TeaTest {

    // Test iced tea pricing
    @Test
    void testIcedTeaPrice() {

        // Arrange
        Tea tea = new Tea(
                TeaType.MATCHA_LATTE,
                Size.LARGE,
                Temperature.ICED,
                MilkType.WHOLE,
                50
        );

        double expectedResult = 5.95;

        // Act
        double result = tea.getPrice();

        // Assert
        assertEquals(expectedResult, result, 0.001);
    }

    // Test hot tea pricing
    @Test
    void testHotTeaPrice() {

        // Arrange
        Tea tea = new Tea(
                TeaType.CHAI_LATTE,
                Size.SMALL,
                Temperature.HOT,
                MilkType.WHOLE,
                100
        );

        double expectedResult = 4.50;

        // Act
        double result = tea.getPrice();

        // Assert
        assertEquals(expectedResult, result, 0.001);
    }

    // Test sweetness customization
    @Test
    void testSweetness() {

        // Arrange
        Tea tea = new Tea(
                TeaType.MATCHA_LATTE,
                Size.LARGE,
                Temperature.ICED,
                MilkType.WHOLE,
                50
        );

        // Act
        tea.setSweetness(75);

        // Assert
        assertEquals(75, tea.getSweetness());
        assertTrue(tea.getDescription().contains("75%"));
    }

    // Test invalid sweetness
    @Test
    void testInvalidSweetness() {

        // Arrange
        Tea tea = new Tea(
                TeaType.MATCHA_LATTE,
                Size.LARGE,
                Temperature.ICED,
                MilkType.WHOLE,
                50
        );

        // Act and Assert
        assertThrows(IllegalArgumentException.class,
                () -> tea.setSweetness(150));

        assertThrows(IllegalArgumentException.class,
                () -> tea.setSweetness(-10));
    }

    // Test invalid temperature
    @Test
    void testInvalidTemperature() {

        // Act and Assert
        assertThrows(IllegalArgumentException.class, () -> {

            Tea tea = new Tea(
                    TeaType.THAI_TEA,
                    Size.SMALL,
                    Temperature.HOT,
                    MilkType.WHOLE,
                    50
            );

            tea.getPrice();
        });
    }

    // Test invalid size
    @Test
    void testInvalidSize() {

        // Act and Assert
        assertThrows(IllegalArgumentException.class, () -> {

            Tea tea = new Tea(
                    TeaType.MATCHA_LATTE,
                    Size.MEDIUM,
                    Temperature.ICED,
                    MilkType.WHOLE,
                    50
            );

            tea.getPrice();
        });
    }

    // Test Streams-based add-on calculation
    @Test
    void testAddOnTotal() {

        // Arrange
        Tea tea = new Tea(
                TeaType.MATCHA_LATTE,
                Size.LARGE,
                Temperature.ICED,
                MilkType.WHOLE,
                50
        );

        double expectedAddOnTotal = 2.35;
        double expectedFinalPrice = 8.30;

        // Act
        tea.addAddOn(new AddOn(AddOnType.ESPRESSO_SHOT, 1));
        tea.addAddOn(new AddOn(AddOnType.VANILLA_SYRUP, 2));

        double addOnTotal = tea.getAddOnTotal();
        double finalPrice = tea.getPrice();

        // Assert
        assertEquals(expectedAddOnTotal, addOnTotal, 0.001);
        assertEquals(expectedFinalPrice, finalPrice, 0.001);
    }
}