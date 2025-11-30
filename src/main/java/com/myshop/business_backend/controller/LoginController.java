package com.myshop.business_backend.controller;

import com.myshop.business_backend.entity.Login;
import com.myshop.business_backend.repository.LoginRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;


import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class LoginController {

    @Autowired
    private LoginRepository loginRepository;

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Map<String, String> request) {

        String email = request.get("email");
        String password = request.get("password");

        try {
            Optional<Login> user = loginRepository.findByEmail(email);

            // If user not found
        if (user.isEmpty()) {
            return ResponseEntity.status(401).body(Map.of("message", "Invalid Email"));
        }

        Login loginUser = user.get(); 

        // Check password
        if (!loginUser.getPassword().equals(password)) {
            return ResponseEntity.status(401).body(Map.of("message", "Invalid Password"));
        }

        // Prepare success response
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Login Successful");
        response.put("userId", loginUser.getLoginId());
        response.put("fullName", loginUser.getFullName());
        response.put("email", loginUser.getEmail());
        response.put("role", loginUser.getRole());

        if (loginUser.getShop() != null) {
            response.put("shopId", loginUser.getShop().getShopId());
            response.put("shopName", loginUser.getShop().getShopName());
        }
        return ResponseEntity.ok(response);

        
        } catch (Exception e) {
            e.printStackTrace();   // <-- shows exact cause
        }
        return null;

        
    }

        
}
