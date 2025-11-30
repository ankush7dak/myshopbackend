package com.myshop.business_backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {

    @GetMapping("/")
    public String home() {
        return "Hello, Spring Boot is working!";
    }
}