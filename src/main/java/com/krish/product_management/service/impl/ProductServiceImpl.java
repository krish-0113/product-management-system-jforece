package com.krish.product_management.service.impl;

import com.krish.product_management.dto.request.ProductRequest;
import com.krish.product_management.dto.response.ProductResponse;
import com.krish.product_management.entity.Product;
import com.krish.product_management.repository.ProductRepository;
import com.krish.product_management.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    @Override
    public ProductResponse createProduct(Long userId, ProductRequest request) {
        Product product = new Product();
        product.setName(request.getProductName());
        product.setDescription(request.getDescription());
        product.setPrice(BigDecimal.valueOf(request.getPrice()));
        product.setQuantity(request.getQuantity());
        product.setEnabled(request.isActive());
        Product savedProduct = productRepository.save(product);

        return mapToResponse(savedProduct);
    }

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
           return mapToResponse(savedProduct);
    }

    @Override
    public ProductResponse getProductById(Long id) {
        Product product = productRepository.findById(id).orElse(null);
        if(product == null) {
            return null;
        }
        return mapToResponse(product);
    }

    public ProductResponse mapToResponse(Product  product) {
        ProductResponse productResponse = new ProductResponse();
        productResponse.setProductName(product.getName());
        productResponse.setDescription(product.getDescription());
        productResponse.setQuantity(product.getQuantity());
        productResponse.setActive(product.isEnabled());
        productResponse.setPrice(product.getPrice());

        return productResponse;
    }

}
