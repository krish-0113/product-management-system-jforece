package com.krish.product_management.dto.response;

import lombok.Data;

@Data
public class CartResponse {
    private long cartId;
    private Long productId;
    private Integer quantity;
    private String productName;


}
