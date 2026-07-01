package com.freshmart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.freshmart.model.CartItem;
import com.freshmart.model.Product;
import com.freshmart.model.User;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<CartItem, Long> {

    // Get all cart items for a specific user
    List<CartItem> findByUser(User user);

    // Find a specific product in user's cart
    Optional<CartItem> findByUserAndProduct(User user, Product product);

    // Delete all cart items for a user (clear cart)
    void deleteByUser(User user);
}