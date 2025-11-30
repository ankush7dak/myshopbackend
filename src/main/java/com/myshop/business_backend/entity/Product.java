package com.myshop.business_backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "t_product")
@Data
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer productId;

    @ManyToOne
    @JoinColumn(name = "shop_id")
    private Shop shop;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private ProductCategory category;

    private String productName;
    private String description;
    private Double price;
    private Integer stock;
    private LocalDateTime createdAt;
    private String productImage;   // <-- Add this

}
