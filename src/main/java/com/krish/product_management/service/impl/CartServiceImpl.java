package com.krish.product_management.service.impl;

import com.krish.product_management.dto.request.AddToCartRequest;
import com.krish.product_management.dto.response.CartResponse;
import com.krish.product_management.repository.CartRepository;
import com.krish.product_management.service.CartService;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;


@Service
@RequestMapping
public class CartServiceImpl implements CartService {
    private CartRepository cartRepository;
    @Override
    public CartResponse addToCart(AddToCartRequest request) {
       return null;
    }
}
