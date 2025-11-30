package com.myshop.business_backend.repository;

import com.myshop.business_backend.entity.Login;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LoginRepository extends JpaRepository<Login, Integer> {

    // Find user by email
    Optional<Login> findByEmail(String email);

    // (Optional) Find by email & password for simple login
    Optional<Login> findByEmailAndPassword(String email, String password);
}
