package com.cesde.testinglab.service;

import com.cesde.testinglab.entity.Product;
import com.cesde.testinglab.repository.ProductRepository;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.*;

import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    private Product product;

    @BeforeEach
    void setUp() {
        product = new Product();
        product.setId(1L);
        product.setName("Laptop Lenovo");
        product.setBasePrice(2_500_000.0);
    }

    @Test
    @DisplayName("create() with valid price saves and returns product")
    void create_validPrice_returnsProduct() {
        // Arrange
        when(productRepository.save(any(Product.class))).thenReturn(product);

        // Act
        Product result = productService.create(product);

        // Assert
        assertNotNull(result);
        assertEquals("Laptop Lenovo", result.getName());
        assertEquals(2_500_000.0, result.getBasePrice());
        assertTrue(result.getActive());
        verify(productRepository).save(any(Product.class));
    }

    @Test
    @DisplayName("create() with negative price throws exception")
    void create_negativePrice_throwException() {
        // Arrange
        product.setBasePrice(-100.0);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> productService.create(product));

        // Verify: repo should NEVER be called
        verify(productRepository, never()).save(any());
    }

    @Test
    @DisplayName("findById() non-existent id throws RuntimeException")
    void findById_doesNotExist_throwsException() {
        // Arrange
        when(productRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException ex = assertThrows(RuntimeException.class, () -> productService.findById(99L));

        assertTrue(ex.getMessage().contains("not found"));
    }
}
