package com.krish.product_management.service;


import com.krish.product_management.dto.request.ProductRequest;
import com.krish.product_management.dto.response.ProductResponse;

import java.util.List;

public interface AdminService {

    ProductResponse updateProduct(Long productId, ProductRequest request);
    List<ProductResponse> getAllProducts();
    ProductResponse getProductById(Long productId);
    void deleteProduct(Long productId);

}