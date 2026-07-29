package com.krish.product_management.service;

import com.krish.product_management.dto.request.AddToCartRequest;
import com.krish.product_management.dto.response.CartResponse;

public interface CartService {
    CartResponse addToCart(AddToCartRequest request);
}
