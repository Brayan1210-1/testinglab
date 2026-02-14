package com.cesde.testinglab.entity;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class ProductTest {

    private Product product;

    @BeforeEach
    void setUp() {
        product = new Product();
        product.setName("Laptop Lenovo");
        product.setBasePrice(2_500_000.0);
        product.setActive(true);
    }

    @Test
    @DisplayName("You must calculate the price with 19% VAT")
    void calculatePriceWithVAT_validPrice_returnsPriceWithVAT() {
        // Arrange
        double expected = 2_500_000.0 * 1.19;

        // Act
        double result = product.calculatePriceWithVAT();

        // Assert
        assertEquals(expected, result, 0.01);
    }

    @Test
    @DisplayName("Negative price throws IllegalArgumentException")
    void calculatePriceWithVAT_negativePrice_throwException() {
        // Arrange
        product.setBasePrice(-500.0);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> product.calculatePriceWithVAT());
    }

    @Test
    @DisplayName("New product has asset set to true by default")
    void newProduct_activeByDefault() {
        // Arrange
        Product newProduct = new Product();
        newProduct.setName("Mouse");
        newProduct.setBasePrice(50_000.0);

        // Assert
        assertTrue(newProduct.getActive());
    }
}
