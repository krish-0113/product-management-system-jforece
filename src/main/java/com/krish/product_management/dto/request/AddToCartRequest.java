package com.krish.product_management.dto.request;

import lombok.Data;

@Data
public class AddToCartRequest {
    private long productId;
    private Integer quantity;
}
