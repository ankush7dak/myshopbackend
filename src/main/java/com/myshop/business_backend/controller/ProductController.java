package com.myshop.business_backend.controller;

import org.springframework.http.MediaType;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.myshop.business_backend.repository.ProductRepository;
import com.myshop.business_backend.service.ProductService;
import com.myshop.business_backend.entity.Product;
import com.myshop.business_backend.dto.UpdateProductDTO;
import com.myshop.business_backend.*;

import java.util.List;
import java.util.Optional;   // ✅ Correct Optional

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ProductController {
    
    @Autowired
    private ProductService objProductService;

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @GetMapping("/products/shop-id/{id}")
    public List<Product> getShopProducts(@PathVariable("id") Integer id) {
        return productRepository.findByShop_ShopId(id);
    }

    @PutMapping("/products/{id}")
    public ResponseEntity<?> updateProduct(
            @PathVariable Integer id,
            @RequestBody UpdateProductDTO dto) {

        Optional<Product> existing = productRepository.findById(id); // ✔️ fixed

        if (existing.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Product not found");
        }

        Product p = existing.get();

        // Update fields
        if (dto.getPrice() != null) p.setPrice(dto.getPrice());
        if (dto.getStock() != null) p.setStock(dto.getStock());

        productRepository.save(p);

        return ResponseEntity.ok("Product updated successfully"); // ✔️ Will return message
    }


    //function for upload new product

    

    @PostMapping(value = "/products/addNewProduct", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> addNewProduct(
            @RequestParam("productName") String productName,
            @RequestParam("productPrice") Double price,
            @RequestParam("productStock") Integer stock,
            @RequestParam("productDescription") String description,
            @RequestParam("productImage") MultipartFile image,
            @RequestParam("categoryId") Integer categoryId,
            @RequestParam("shopId") Integer shopId
    ) {
        try {
            objProductService.saveProduct(
                    productName, price, stock, description, image, categoryId, shopId
            );
            return ResponseEntity.ok("Product saved successfully");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }





}
