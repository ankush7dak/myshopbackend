package com.myshop.business_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.myshop.business_backend.entity.Product;
import java.util.List;


public interface ProductRepository extends JpaRepository<Product, Integer> {
    List<Product> findByShop_ShopId (Integer shopId);
}
