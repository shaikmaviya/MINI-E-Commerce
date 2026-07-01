package com.freshmart.service;

import com.freshmart.model.Product;
import com.freshmart.repository.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // ✅ GET all products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // ✅ GET product by ID
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // ✅ GET products by category
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    // ✅ SEARCH products by name
    public List<Product> searchProducts(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }

    // ✅ GET products by price range
    public List<Product> getProductsByPriceRange(double min, double max) {
        return productRepository.findByPriceBetween(min, max);
    }

    // ✅ SAVE new product (used by DataSeeder)
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }
}