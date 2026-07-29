package com.krish.product_management.dto.response;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductResponse {
    private String productName;
    private String description;
    private double price;
    private int quantity;
    private String category;
    private boolean active;

    public void setPrice(BigDecimal price) {
    }
}
