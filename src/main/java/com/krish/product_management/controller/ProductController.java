package com.krish.product_management.controller;

import com.krish.product_management.dto.request.ProductRequest;
import com.krish.product_management.dto.response.ProductResponse;
import com.krish.product_management.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @PostMapping("/add/{userId}")
    public ProductResponse addProduct(@PathVariable Long userId, @RequestBody ProductRequest request) {
        System.out.println("Calling add feeback service ");
        return productService.createProduct(userId, request);
    }

    @PutMapping("/update/{productId}")
    public ProductResponse updateProduct(@PathVariable Long productId, @RequestBody ProductRequest request) {
        return productService.updateProduct(productId, request);
    }

    @GetMapping("/{productId}")
    public ProductResponse getProductById(@PathVariable Long productId) {
        return productService.getProductById(productId);
    }



}
