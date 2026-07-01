package com.freshmart.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.freshmart.model.Product;
import com.freshmart.repository.ProductRepository;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {

        // Only seed if database is empty
        if (productRepository.count() > 0) {
            return;
        }

        // 🍎 Fruits
        productRepository.save(new Product(null, "Apple", "Fresh red apples", 50.0, "fruits", "🍎", 100, "kg"));
        productRepository.save(new Product(null, "Banana", "Ripe yellow bananas", 30.0, "fruits", "🍌", 150, "dozen"));
        productRepository.save(new Product(null, "Orange", "Juicy oranges", 60.0, "fruits", "🍊", 80, "kg"));
        productRepository.save(new Product(null, "Mango", "Sweet mangoes", 90.0, "fruits", "🥭", 60, "kg"));
        productRepository.save(new Product(null, "Grapes", "Seedless green grapes", 70.0, "fruits", "🍇", 50, "kg"));

        // 🥦 Vegetables
        productRepository.save(new Product(null, "Broccoli", "Fresh green broccoli", 40.0, "vegetables", "🥦", 70, "piece"));
        productRepository.save(new Product(null, "Carrot", "Crunchy carrots", 35.0, "vegetables", "🥕", 90, "kg"));
        productRepository.save(new Product(null, "Tomato", "Ripe red tomatoes", 25.0, "vegetables", "🍅", 120, "kg"));
        productRepository.save(new Product(null, "Potato", "Fresh potatoes", 20.0, "vegetables", "🥔", 200, "kg"));
        productRepository.save(new Product(null, "Onion", "Fresh onions", 22.0, "vegetables", "🧅", 180, "kg"));

        // 🥛 Dairy
        productRepository.save(new Product(null, "Milk", "Full cream milk", 60.0, "dairy", "🥛", 100, "litre"));
        productRepository.save(new Product(null, "Cheese", "Cheddar cheese block", 150.0, "dairy", "🧀", 40, "piece"));
        productRepository.save(new Product(null, "Butter", "Salted butter", 80.0, "dairy", "🧈", 50, "piece"));
        productRepository.save(new Product(null, "Yogurt", "Fresh curd", 45.0, "dairy", "🥣", 60, "piece"));
        productRepository.save(new Product(null, "Eggs", "Farm fresh eggs", 70.0, "dairy", "🥚", 200, "dozen"));

        // 🌾 Grains
        productRepository.save(new Product(null, "Rice", "Basmati rice", 80.0, "grains", "🍚", 100, "kg"));
        productRepository.save(new Product(null, "Wheat Flour", "Whole wheat atta", 45.0, "grains", "🌾", 120, "kg"));
        productRepository.save(new Product(null, "Oats", "Rolled oats", 90.0, "grains", "🥣", 50, "kg"));

        // 🍪 Snacks
        productRepository.save(new Product(null, "Chips", "Crispy potato chips", 20.0, "snacks", "🍟", 150, "piece"));
        productRepository.save(new Product(null, "Cookies", "Chocolate chip cookies", 35.0, "snacks", "🍪", 100, "piece"));
        productRepository.save(new Product(null, "Chocolate", "Milk chocolate bar", 50.0, "snacks", "🍫", 80, "piece"));

        System.out.println("✅ FreshMart products seeded successfully!");
    }
}