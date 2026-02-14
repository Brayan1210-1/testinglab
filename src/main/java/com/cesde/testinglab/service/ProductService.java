package com.cesde.testinglab.service;

import com.cesde.testinglab.entity.Product;
import com.cesde.testinglab.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Product create(Product product) {
        if (product.getBasePrice() == null || product.getBasePrice() <= 0) {
            throw new IllegalArgumentException("The base price must be greater than zero");
        }

        return productRepository.save(product);
    }

    public Product findById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }

    public List<Product> listAssets() {
        return productRepository.findByActiveTrue();
    }

    public List<Product> listExpensive(Double minPrice) {
        return productRepository.findByBasePriceGreaterThan(minPrice);
    }
}
