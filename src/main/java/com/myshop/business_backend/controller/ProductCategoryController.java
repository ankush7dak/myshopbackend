package com.myshop.business_backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.myshop.business_backend.repository.ProductCategoryRepository;
import com.myshop.business_backend.entity.Product;
import com.myshop.business_backend.entity.ProductCategory;
import java.util.List;
import java.util.Optional;
import java.time.LocalDateTime;
import java.util.*;

import com.myshop.business_backend.dto.InsertNewCategoryDTO;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "*")
public class ProductCategoryController {
    private final ProductCategoryRepository categoryRepository;
    LocalDateTime localdate = LocalDateTime.now();

    public ProductCategoryController(ProductCategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @GetMapping
    public List<ProductCategory> getAllCategories() {
        return categoryRepository.findAll();
    }

    @GetMapping("/shop-id/{id}")
    public List<ProductCategory> getAllCategoriesForShop(@PathVariable("id") Integer id) {
        return categoryRepository.findCategoryByshopId(id);
    }

    @PutMapping("/addNewProduct")
    public ResponseEntity<?> addNewProduct(
        @RequestBody InsertNewCategoryDTO objInsertCategoryDTO){
            // ProductCategoryRepository objProductCategoryRepository;

            Optional<ProductCategory> existing = categoryRepository.findByCategoryNameAndShopId(objInsertCategoryDTO.getCategoryName(),objInsertCategoryDTO.getShopId()); // ✔️ fixed
            
            if (!existing.isEmpty()) {


                return ResponseEntity.status(HttpStatus.CONFLICT) // 409
                        .body("Category already exists");
            }


            ProductCategory pc = new ProductCategory();
            pc.setCreatedAt(localdate);
            pc.setShopId(objInsertCategoryDTO.getShopId());
            pc.setCategoryName(objInsertCategoryDTO.getCategoryName());

            categoryRepository.save(pc);
            return ResponseEntity.ok("Category Section updated");
    }
}
