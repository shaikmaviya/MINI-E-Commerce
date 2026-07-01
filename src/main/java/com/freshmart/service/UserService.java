package com.freshmart.service;

import com.freshmart.model.User;
import com.freshmart.repository.UserRepository;
import com.freshmart.security.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // ✅ REGISTER new user
    public Map<String, String> register(String fullName, String email, String password) {
        Map<String, String> response = new HashMap<>();

        if (userRepository.existsByEmail(email)) {
            response.put("error", "Email already registered!");
            return response;
        }

        User user = new User();
        user.setFullName(fullName);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole("USER");

        userRepository.save(user);

        response.put("message", "Registration successful! Please login.");
        return response;
    }

    // ✅ LOGIN existing user
    public Map<String, String> login(String email, String password) {
        Map<String, String> response = new HashMap<>();

        Optional<User> userOptional = userRepository.findByEmail(email);

        if (userOptional.isEmpty()) {
            response.put("error", "Email not found!");
            return response;
        }

        User user = userOptional.get();

        if (!passwordEncoder.matches(password, user.getPassword())) {
            response.put("error", "Wrong password!");
            return response;
        }

        String token = jwtUtil.generateToken(user.getEmail());

        response.put("token", token);
        response.put("fullName", user.getFullName());
        response.put("email", user.getEmail());
        response.put("message", "Login successful!");

        return response;
    }

    // ✅ GET user by email
    public Optional<User> getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}