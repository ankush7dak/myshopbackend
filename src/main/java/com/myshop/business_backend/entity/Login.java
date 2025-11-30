package com.myshop.business_backend.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "t_login_details")
@Data
public class Login {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Integer loginId;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(nullable = false)
    private String role;

    @ManyToOne
    @JoinColumn(name = "shop_id")
    private Shop shop;

}
