package com.krish.product_management.service.impl;


import com.krish.product_management.dto.request.ProductRequest;
import com.krish.product_management.dto.response.ProductResponse;
import com.krish.product_management.entity.Product;
import com.krish.product_management.repository.ProductRepository;
import com.krish.product_management.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final ProductRepository productRepository;

    @Override
    public ProductResponse updateProduct(Long productId, ProductRequest request) {

        Product product = productRepository.findById(request.getId()).orElse(null);
        if(product == null) {
            return null;
        }
        product.setName(request.getProductName());
        product.setDescription(request.getDescription());
        product.setPrice(BigDecimal.valueOf(request.getPrice()));
        product.setQuantity(request.getQuantity());
        product.setEnabled(request.isActive());
        Product savedProduct = productRepository.save(product);
        return convertToResponse(savedProduct);
    }


    @Override
    public List<ProductResponse> getAllProducts() {

        List<Product> productList = productRepository.findAll();
        List<ProductResponse> responseList = new ArrayList<>();
        for (Product product : productList) {
            responseList.add(convertToResponse(product));
        }

        return responseList;
    }

    @Override
    public ProductResponse getProductById(Long productId) {
        Product product = productRepository.findById(productId).orElse(null);
        if (product == null) {
            return null;
        }

        return convertToResponse(product);
    }

    @Override
    public void deleteProduct(Long productId) {
        productRepository.deleteById(productId);
    }

    private ProductResponse convertToResponse(Product product) {

        ProductResponse ProductResponse = new ProductResponse();

        ProductResponse productResponse = new ProductResponse();
        productResponse.setProductName(product.getName());
        productResponse.setDescription(product.getDescription());
        productResponse.setQuantity(product.getQuantity());
        productResponse.setActive(product.isEnabled());
        productResponse.setPrice(product.getPrice());

        return productResponse;

    }
}