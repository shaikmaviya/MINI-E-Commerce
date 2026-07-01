package com.freshmart.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.freshmart.service.CartService;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    // ADD item to cart
    @PostMapping("/add")
    public Map<String, Object> addToCart(@RequestBody Map<String, Object> body, Authentication auth) {
        String email = auth.getName();
        Long productId = Long.valueOf(body.get("productId").toString());
        int quantity = body.get("quantity") != null ? Integer.parseInt(body.get("quantity").toString()) : 1;

        return cartService.addToCart(email, productId, quantity);
    }

    // GET user's cart
    @GetMapping
    public Map<String, Object> getCart(Authentication auth) {
        String email = auth.getName();
        return cartService.getCart(email);
    }

    // REMOVE item from cart
    @DeleteMapping("/{cartItemId}")
    public Map<String, String> removeFromCart(@PathVariable Long cartItemId, Authentication auth) {
        String email = auth.getName();
        return cartService.removeFromCart(email, cartItemId);
    }

    // CLEAR entire cart
    @DeleteMapping("/clear")
    public Map<String, String> clearCart(Authentication auth) {
        String email = auth.getName();
        return cartService.clearCart(email);
    }
}