package com.pluralsight.models;

import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.beverages.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FrappeTest {

    // Test small frappe pricing
    @Test
    void testSmallFrappePrice() {

        // Arrange
        Frappe frappe = new Frappe(
                FrappeType.MOCHA,
                Size.SMALL,
                MilkType.WHOLE
        );

        double expectedResult = 5.50;

        // Act
        double result = frappe.getPrice();

        // Assert
        assertEquals(expectedResult, result, 0.001);
    }

    // Test large frappe pricing
    @Test
    void testLargeFrappePrice() {

        // Arrange
        Frappe frappe = new Frappe(
                FrappeType.MOCHA,
                Size.LARGE,
                MilkType.WHOLE
        );

        double expectedResult = 6.00;

        // Act
        double result = frappe.getPrice();

        // Assert
        assertEquals(expectedResult, result, 0.001);
    }

    // Test blended temperature
    @Test
    void testBlendedTemperature() {

        // Arrange
        Frappe frappe = new Frappe(
                FrappeType.MOCHA,
                Size.LARGE,
                MilkType.WHOLE
        );

        // Act
        Temperature result = frappe.getTemperature();

        // Assert
        assertEquals(Temperature.BLENDED, result);
    }

    // Test invalid medium size
    @Test
    void testInvalidSize() {

        // Act and Assert
        assertThrows(IllegalArgumentException.class, () -> {

            Frappe frappe = new Frappe(
                    FrappeType.MOCHA,
                    Size.MEDIUM,
                    MilkType.WHOLE
            );

            frappe.getPrice();
        });
    }

    // Test Streams-based add-on calculation
    @Test
    void testAddOnTotal() {

        // Arrange
        Frappe frappe = new Frappe(
                FrappeType.MOCHA,
                Size.LARGE,
                MilkType.WHOLE
        );

        double expectedAddOnTotal = 2.30;
        double expectedFinalPrice = 8.30;

        // Act
        frappe.addAddOn(new AddOn(AddOnType.ESPRESSO_SHOT, 2));
        frappe.addAddOn(new AddOn(AddOnType.VANILLA_SYRUP, 1));

        double addOnTotal = frappe.getAddOnTotal();
        double finalPrice = frappe.getPrice();

        // Assert
        assertEquals(expectedAddOnTotal, addOnTotal, 0.001);
        assertEquals(expectedFinalPrice, finalPrice, 0.001);
    }
}
