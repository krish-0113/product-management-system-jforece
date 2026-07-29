package com.krish.product_management.service;

import com.krish.product_management.dto.request.ProductRequest;
import com.krish.product_management.dto.response.ProductResponse;

public interface ProductService {

    ProductResponse  createProduct(Long userId, ProductRequest request);
    ProductResponse updateProduct(Long productId, ProductRequest request);
    ProductResponse getProductById(Long request);



}
