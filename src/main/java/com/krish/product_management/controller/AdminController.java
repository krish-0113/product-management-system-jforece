package com.krish.product_management.controller;



import com.krish.product_management.dto.request.ProductRequest;
import com.krish.product_management.dto.response.ProductResponse;
import com.krish.product_management.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/products")
    public List<ProductResponse> getAllFeedbacks() {
        return adminService.getAllProducts();
    }

    @GetMapping("/products/{id}")
    public ProductResponse getFeedbackById(@PathVariable Long id) {
        return adminService.getProductById(id);
    }

    @PutMapping("/products/{id}")
    public ProductResponse updateFeedback(@PathVariable Long id, @RequestBody ProductRequest request){
        return adminService.updateProduct(id, request);
    }

    @DeleteMapping("/products/{id}")
    public String deleteFeedback(@PathVariable Long id) {
        adminService.deleteProduct(id);
        return "Product deleted successfully.";
    }
}