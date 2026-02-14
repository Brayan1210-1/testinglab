package com.cesde.testinglab.repository;

import com.cesde.testinglab.entity.Product;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@ActiveProfiles("test")
public class ProductRepositoryIT {
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    @DisplayName("findByActiveTrue returns only active items")
    void findByActiveTrue_isActive_returnsList() {
        // Arrange
        Product active = new Product();
        active.setName("Laptop Lenovo");
        active.setBasePrice(2_500_000.0);

        entityManager.persist(active);

        Product inactive = new Product();
        inactive.setName("Mouse");
        inactive.setBasePrice(50_000.0);
        inactive.setActive(false);

        entityManager.persist(inactive);

        entityManager.flush();

        // Act
        List<Product> actives = productRepository.findByActiveTrue();

        // Assert
        assertEquals(1, actives.size());
        assertEquals("Laptop Lenovo", actives.getFirst().getName());
    }
}
