package com.pluralsight.models;

import com.pluralsight.enumerations.Size;
import com.pluralsight.enumerations.beverages.*;
import com.pluralsight.enumerations.sandwhiches.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MenuTest {

    // Instance variables
    private Menu<Beverage> menu;
    private Coffee coffee;
    private Tea tea;

    // Initialize a new menu before each test
    @BeforeEach
    void setUp() {

        menu = new Menu<>();

        coffee = new Coffee(
                CoffeeType.MOCHA,
                Size.MEDIUM,
                Temperature.HOT,
                MilkType.WHOLE,
                false
        );

        tea = new Tea(
                TeaType.MATCHA_LATTE,
                Size.LARGE,
                Temperature.ICED,
                MilkType.WHOLE,
                50
        );
    }

    // Test empty menu
    @Test
    void testEmptyMenu() {

        // Act
        boolean result = menu.getItems().isEmpty();

        // Assert
        assertTrue(result);
    }

    // Test adding a menu item
    @Test
    void testAddItem() {

        // Act
        menu.addItem(coffee);

        // Assert
        assertEquals(1, menu.getItems().size());
        assertTrue(menu.getItems().contains(coffee));
    }

    // Test adding multiple menu items
    @Test
    void testMultipleItems() {

        // Act
        menu.addItem(coffee);
        menu.addItem(tea);

        // Assert
        assertEquals(2, menu.getItems().size());
        assertTrue(menu.getItems().contains(coffee));
        assertTrue(menu.getItems().contains(tea));
    }

    // Test finding an item using Java Streams
    @Test
    void testFindByName() {

        // Arrange
        menu.addItem(coffee);
        menu.addItem(tea);

        // Act
        Beverage result = menu.findByName("Mocha Espresso");

        // Assert
        assertSame(coffee, result);
    }

    // Test case-insensitive search
    @Test
    void testCaseInsensitiveSearch() {

        // Arrange
        menu.addItem(coffee);

        // Act
        Beverage result = menu.findByName("mocha espresso");

        // Assert
        assertSame(coffee, result);
    }

    // Test searching for a nonexistent item
    @Test
    void testItemNotFound() {

        // Arrange
        menu.addItem(coffee);

        // Act
        Beverage result = menu.findByName("Pizza");

        // Assert
        assertNull(result);
    }

    // Test defensive copying
    @Test
    void testDefensiveCopy() {

        // Arrange
        menu.addItem(coffee);

        // Act and Assert
        assertThrows(UnsupportedOperationException.class,
                () -> menu.getItems().add(tea));

        assertEquals(1, menu.getItems().size());
    }

    // Test null item validation
    @Test
    void testNullItem() {

        // Act and Assert
        assertThrows(IllegalArgumentException.class,
                () -> menu.addItem(null));
    }

    // Test generic menu with sandwiches
    @Test
    void testSandwichMenu() {

        // Arrange
        Menu<Sandwich> sandwichMenu = new Menu<>();

        Sandwich sandwich = new Sandwich(
                "Custom Sandwich",
                Size.MEDIUM,
                BreadType.SOURDOUGH,
                true,
                IncludedSideType.CHIPS
        );

        // Act
        sandwichMenu.addItem(sandwich);

        Sandwich result = sandwichMenu.findByName("Custom Sandwich");

        // Assert
        assertEquals(1, sandwichMenu.getItems().size());
        assertSame(sandwich, result);
    }

    // Test generic menu with sides
    @Test
    void testSideMenu() {

        // Arrange
        Menu<Side> sideMenu = new Menu<>();
        Side side = new Side(SideType.CAESAR_SALAD);

        // Act
        sideMenu.addItem(side);

        Side result = sideMenu.findByName("Caesar Salad");

        // Assert
        assertEquals(1, sideMenu.getItems().size());
        assertSame(side, result);
    }

    // Test menu containing different product categories
    @Test
    void testMixedMenu() {

        // Arrange
        Menu<MenuItem> fullMenu = new Menu<>();
        Side side = new Side(SideType.CAESAR_SALAD);

        // Act
        fullMenu.addItem(coffee);
        fullMenu.addItem(tea);
        fullMenu.addItem(side);

        // Assert
        assertEquals(3, fullMenu.getItems().size());
    }
}