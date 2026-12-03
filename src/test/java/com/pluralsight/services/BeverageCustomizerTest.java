package com.pluralsight.services;

import com.pluralsight.models.*;
import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.beverages.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BeverageCustomizerTest {

    // Instance variables
    private BeverageCustomizer customizer;
    private Coffee coffee;

    // Initialize the customizer before each test
    @BeforeEach
    void setUp() {

        customizer = new BeverageCustomizer();

        coffee = customizer.customizeCoffee(
                CoffeeType.MOCHA,
                Size.MEDIUM,
                Temperature.HOT,
                MilkType.WHOLE,
                false
        );
    }

    // Test creating a customized coffee
    @Test
    void testCustomizeCoffee() {

        // Act
        Coffee result = customizer.customizeCoffee(
                CoffeeType.MOCHA,
                Size.MEDIUM,
                Temperature.HOT,
                MilkType.WHOLE,
                false
        );

        // Assert
        assertNotNull(result);
        assertEquals(5.10, result.getPrice(), 0.001);
    }

    // Test creating a decaf coffee
    @Test
    void testCustomizeDecafCoffee() {

        // Act
        Coffee result = customizer.customizeCoffee(
                CoffeeType.MOCHA,
                Size.MEDIUM,
                Temperature.HOT,
                MilkType.WHOLE,
                true
        );

        // Assert
        assertNotNull(result);
        assertEquals(5.10, result.getPrice(), 0.001);
    }

    // Test creating a customized tea
    @Test
    void testCustomizeTea() {

        // Act
        Tea result = customizer.customizeTea(
                TeaType.MATCHA_LATTE,
                Size.LARGE,
                Temperature.ICED,
                MilkType.WHOLE,
                50
        );

        // Assert
        assertNotNull(result);
        assertEquals(5.95, result.getPrice(), 0.001);
    }

    // Test creating a customized frappe
    @Test
    void testCustomizeFrappe() {

        // Act
        Frappe result = customizer.customizeFrappe(
                FrappeType.MOCHA,
                Size.SMALL,
                MilkType.WHOLE
        );

        // Assert
        assertNotNull(result);
        assertEquals(5.50, result.getPrice(), 0.001);
    }

    // Test creating a customized smoothie
    @Test
    void testCustomizeSmoothie() {

        // Act
        Smoothie result = customizer.customizeSmoothie(
                SmoothieType.MANGO_MANIA,
                Size.SMALL,
                MilkType.NONE
        );

        // Assert
        assertNotNull(result);
        assertEquals(6.90, result.getPrice(), 0.001);
    }

    // Test adding a single add-on
    @Test
    void testAddAddOn() {

        // Act
        customizer.addAddOn(coffee, AddOnType.ESPRESSO_SHOT, 1);

        // Assert
        assertEquals(1, coffee.getAddOns().size());
        assertEquals(5.85, coffee.getPrice(), 0.001);
    }

    // Test adding multiple add-ons
    @Test
    void testMultipleAddOns() {

        // Act
        customizer.addAddOn(coffee, AddOnType.ESPRESSO_SHOT, 2);
        customizer.addAddOn(coffee, AddOnType.VANILLA_SYRUP, 1);

        // Assert
        assertEquals(2, coffee.getAddOns().size());
        assertEquals(2.30, coffee.getAddOnTotal(), 0.001);
        assertEquals(7.40, coffee.getPrice(), 0.001);
    }

    // Test removing an existing add-on
    @Test
    void testRemoveAddOn() {

        // Arrange
        customizer.addAddOn(coffee, AddOnType.ESPRESSO_SHOT, 2);
        AddOn addOn = coffee.getAddOns().get(0);

        // Act
        customizer.removeAddOn(coffee, addOn);

        // Assert
        assertTrue(coffee.getAddOns().isEmpty());
        assertEquals(5.10, coffee.getPrice(), 0.001);
    }

    // Test adding an add-on to a different beverage type
    @Test
    void testTeaAddOn() {

        // Arrange
        Tea tea = customizer.customizeTea(
                TeaType.MATCHA_LATTE,
                Size.LARGE,
                Temperature.ICED,
                MilkType.WHOLE,
                50
        );

        // Act
        customizer.addAddOn(tea, AddOnType.VANILLA_SYRUP, 1);

        // Assert
        assertEquals(1, tea.getAddOns().size());
        assertEquals(6.75, tea.getPrice(), 0.001);
    }

    // Test invalid add-on quantity
    @Test
    void testInvalidAddOnQuantity() {

        // Act and Assert
        assertThrows(IllegalArgumentException.class,
                () -> customizer.addAddOn(
                        coffee, AddOnType.ESPRESSO_SHOT, 0
                ));
    }

    // Test invalid add-on type
    @Test
    void testInvalidAddOnType() {

        // Act and Assert
        assertThrows(IllegalArgumentException.class,
                () -> customizer.addAddOn(coffee, null, 1));
    }

    // Test adding an add-on to a null beverage
    @Test
    void testAddOnWithNullBeverage() {

        // Act and Assert
        assertThrows(IllegalArgumentException.class,
                () -> customizer.addAddOn(
                        null, AddOnType.ESPRESSO_SHOT, 1
                ));
    }

    // Test removing an add-on from a null beverage
    @Test
    void testRemoveAddOnWithNullBeverage() {

        // Arrange
        AddOn addOn = new AddOn(AddOnType.ESPRESSO_SHOT, 1);

        // Act and Assert
        assertThrows(IllegalArgumentException.class,
                () -> customizer.removeAddOn(null, addOn));
    }

    // Test invalid tea sweetness
    @Test
    void testInvalidSweetness() {

        // Act and Assert
        assertThrows(IllegalArgumentException.class,
                () -> customizer.customizeTea(
                        TeaType.MATCHA_LATTE,
                        Size.LARGE,
                        Temperature.ICED,
                        MilkType.WHOLE,
                        150
                ));
    }

    // Test whether each customized beverage is a separate object
    @Test
    void testIndependentBeverages() {

        // Arrange
        Coffee anotherCoffee = customizer.customizeCoffee(
                CoffeeType.MOCHA,
                Size.MEDIUM,
                Temperature.HOT,
                MilkType.WHOLE,
                false
        );

        // Act
        customizer.addAddOn(coffee, AddOnType.ESPRESSO_SHOT, 1);

        // Assert
        assertNotSame(coffee, anotherCoffee);
        assertEquals(5.85, coffee.getPrice(), 0.001);
        assertEquals(5.10, anotherCoffee.getPrice(), 0.001);
    }
}