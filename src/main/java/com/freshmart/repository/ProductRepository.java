package com.freshmart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.freshmart.model.Product;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Get all products by category (fruits, veggies etc)
    List<Product> findByCategory(String category);

    // Search products by name
    List<Product> findByNameContainingIgnoreCase(String name);

    // Get products within a price range
    List<Product> findByPriceBetween(double minPrice, double maxPrice);
}