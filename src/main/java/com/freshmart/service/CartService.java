package com.freshmart.service;

import com.freshmart.model.CartItem;
import com.freshmart.model.Product;
import com.freshmart.model.User;
import com.freshmart.repository.CartRepository;
import com.freshmart.repository.ProductRepository;
import com.freshmart.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    // ✅ ADD item to cart
    public Map<String, Object> addToCart(String email, Long productId, int quantity) {
        Map<String, Object> response = new HashMap<>();

        Optional<User> userOptional = userRepository.findByEmail(email);
        if (userOptional.isEmpty()) {
            response.put("error", "User not found!");
            return response;
        }

        Optional<Product> productOptional = productRepository.findById(productId);
        if (productOptional.isEmpty()) {
            response.put("error", "Product not found!");
            return response;
        }

        User user = userOptional.get();
        Product product = productOptional.get();

        Optional<CartItem> existingItem = cartRepository.findByUserAndProduct(user, product);

        if (existingItem.isPresent()) {
            CartItem cartItem = existingItem.get();
            cartItem.setQuantity(cartItem.getQuantity() + quantity);
            cartRepository.save(cartItem);
            response.put("message", "Cart updated!");
        } else {
            CartItem cartItem = new CartItem();
            cartItem.setUser(user);
            cartItem.setProduct(product);
            cartItem.setQuantity(quantity);
            cartRepository.save(cartItem);
            response.put("message", "Item added to cart!");
        }

        return response;
    }

    // ✅ GET all cart items for user
    public Map<String, Object> getCart(String email) {
        Map<String, Object> response = new HashMap<>();

        Optional<User> userOptional = userRepository.findByEmail(email);
        if (userOptional.isEmpty()) {
            response.put("error", "User not found!");
            return response;
        }

        User user = userOptional.get();
        List<CartItem> cartItems = cartRepository.findByUser(user);

        double total = 0;
        for (CartItem item : cartItems) {
            total += item.getProduct().getPrice() * item.getQuantity();
        }

        response.put("cartItems", cartItems);
        response.put("totalPrice", total);
        response.put("itemCount", cartItems.size());

        return response;
    }

    // ✅ REMOVE item from cart
    public Map<String, String> removeFromCart(String email, Long cartItemId) {
        Map<String, String> response = new HashMap<>();

        Optional<CartItem> cartItem = cartRepository.findById(cartItemId);

        if (cartItem.isEmpty()) {
            response.put("error", "Cart item not found!");
            return response;
        }

        if (!cartItem.get().getUser().getEmail().equals(email)) {
            response.put("error", "Unauthorized!");
            return response;
        }

        cartRepository.deleteById(cartItemId);
        response.put("message", "Item removed from cart!");

        return response;
    }

    // ✅ CLEAR entire cart
    public Map<String, String> clearCart(String email) {
        Map<String, String> response = new HashMap<>();

        Optional<User> userOptional = userRepository.findByEmail(email);
        if (userOptional.isEmpty()) {
            response.put("error", "User not found!");
            return response;
        }

        cartRepository.deleteByUser(userOptional.get());
        response.put("message", "Cart cleared!");

        return response;
    }
}