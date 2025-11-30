package com.myshop.business_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.myshop.business_backend.entity.Shop;

public interface ShopRepository extends JpaRepository<Shop, Integer> {
}
