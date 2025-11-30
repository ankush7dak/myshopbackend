package com.myshop.business_backend.repository;

import java.util.List;
import java.util.Locale.Category;
import java.util.Optional;   // ✅ Correct Optional
import org.springframework.data.jpa.repository.JpaRepository;

import com.myshop.business_backend.entity.Product;
import com.myshop.business_backend.entity.ProductCategory;

public interface ProductCategoryRepository extends JpaRepository<ProductCategory, Integer> {
        List<ProductCategory> findCategoryByshopId (Integer shopId);
        Optional <ProductCategory> findByCategoryNameAndShopId(String categoryName, Integer shopId);

}
