package com.myshop.business_backend.controller;

import org.springframework.web.bind.annotation.*;
import com.myshop.business_backend.repository.ShopRepository;
import com.myshop.business_backend.entity.Shop;
import java.util.List;

@RestController
@RequestMapping("/api/shops")
@CrossOrigin(origins = "*")
public class ShopController {
    private final ShopRepository shopRepository;

    public ShopController(ShopRepository shopRepository) {
        this.shopRepository = shopRepository;
    }

    @GetMapping
    public List<Shop> getAllShops() {
        return shopRepository.findAll();
    }
}
