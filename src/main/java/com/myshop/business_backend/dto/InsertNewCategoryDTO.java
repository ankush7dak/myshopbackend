package com.myshop.business_backend.dto;

import lombok.Data;

@Data
public class InsertNewCategoryDTO {
    private Integer shopId;
    private String categoryName;
}
