package com.myshop.business_backend.dto;

import lombok.Data;

@Data
public class UpdateProductDTO {
    private Double price;
    private Integer stock;
}
