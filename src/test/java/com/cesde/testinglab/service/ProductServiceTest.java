package com.cesde.testinglab.service;

import com.cesde.testinglab.entity.Product;
import com.cesde.testinglab.repository.ProductRepository;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.*;

import java.util.ArrayList;
import java.util.List;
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

    private Product productY;

    private List<Product> products;

    @BeforeEach
    void setUp() {
        product = new Product();
        product.setId(1L);
        product.setName("Laptop Lenovo");
        product.setBasePrice(2_500_000.0);

        productY = new Product();
        productY.setId(2L);
        productY.setName("Mouse gamer");
        productY.setBasePrice(100_000.0);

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
    @DisplayName("create() with null price throws exception")
    void create_nullPrice_throwException() {
        //Arrange
        product.setBasePrice(null);

        //Act y assert
        assertThrows(IllegalArgumentException.class, () -> productService.create(product));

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

    @Test
    @DisplayName("findById() with id valid")
    void findById_productExist_returnProduct (){
        //Arrange
       when(productRepository.findById(1L)).thenReturn(Optional.of(product));

       //Act
        Product result = productService.findById(1L);

        //Assert
        assertNotNull(result);
        assertEquals("Laptop Lenovo", result.getName());
    }

    @Test
    @DisplayName("listAssets() products with active true list of products  ")
    void listAssets_twoProductsTrue_returnProducts (){
        //Arrange
        products = new ArrayList<Product>();
        products.add(product);
        products.add(productY);

        when(productRepository.findByActiveTrue()).thenReturn(products);

        //Act
        List<Product> result = productService.listAssets();

        //assert
        assertEquals(2, result.size());
        assertEquals("Laptop Lenovo", result.get(0).getName());
        assertEquals("Mouse gamer", result.get(1).getName());
        assertTrue(result.get(0).getActive());
        assertTrue(result.get(1).getActive());
        }

   @Test
    @DisplayName("listExpensive(Double minPrice) products with price greater Than 90.000 return two products")
    void listExpensive_twoProducts_returnProduct (){
        products = new ArrayList<Product>();
       products.add(product);
       products.add(productY);

       //arrange
       when(productRepository.findByBasePriceGreaterThan(90_000.0)).thenReturn(products);

       //Act
       List<Product> result = productService.listExpensive(90_000.0);

       //Assert
       assertEquals(2, products.size());
       assertTrue(products.get(0).getBasePrice() > 90_000.0);
       assertTrue(products.get(1).getBasePrice() > 90_000.0);
   }

}
