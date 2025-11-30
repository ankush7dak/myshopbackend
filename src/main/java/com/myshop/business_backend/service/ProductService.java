package com.myshop.business_backend.service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.myshop.business_backend.entity.Product;
import com.myshop.business_backend.entity.ProductCategory;
import com.myshop.business_backend.entity.Shop;
import com.myshop.business_backend.repository.ProductRepository;

@Service
public class ProductService {

    private final String UPLOAD_DIR = "C:/Users/Ankush kumar/Documents/myshop/business-backend/src/main/resources/static/uploads";

    @Autowired
    private ProductRepository productRepo;

    public void saveProduct(
            String productName,
            Double price,
            Integer stock,
            String description,
            MultipartFile image,
            Integer categoryId,
            Integer shopId
    ) throws IOException {

        // 1. Create uploads folder if not exists
        File folder = new File(UPLOAD_DIR);
        if (!folder.exists()) folder.mkdirs();

        // 2. Unique filename
        String fileName = System.currentTimeMillis() + "_" + image.getOriginalFilename();

        // 3. Complete physical path
        String filePath = Paths.get(UPLOAD_DIR, fileName).toString();

        // 4. Save file to disk
        image.transferTo(new File(filePath));

        // 5. Create Product object
        Product p = new Product();
        p.setProductName(productName);
        p.setPrice(price);
        p.setStock(stock);
        p.setDescription(description);

        // 6. Set Category
        ProductCategory category = new ProductCategory();
        category.setCategoryId(categoryId);
        p.setCategory(category);

        // 7. Set Shop
        Shop shop = new Shop();
        shop.setShopId(shopId);
        p.setShop(shop);

        // 8. Save only relative path in DB
        p.setProductImage("uploads/" + fileName);

        // 9. Save product to DB
        productRepo.save(p);
    }
}
