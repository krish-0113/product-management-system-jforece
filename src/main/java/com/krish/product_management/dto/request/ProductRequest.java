package com.krish.product_management.dto.request;

import lombok.Data;

@Data
public class ProductRequest {
    private Long id;
    private String productName;
    private String description;
    private double price;
    private int quantity;
    private String category;
    private boolean active;

}
