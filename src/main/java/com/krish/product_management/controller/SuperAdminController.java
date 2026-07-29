package com.krish.product_management.controller;

import com.krish.product_management.dto.request.CreateAdminRequest;
import com.krish.product_management.dto.response.UserResponse;
import com.krish.product_management.service.SuperAdminService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/super")
@RequiredArgsConstructor
public class SuperAdminController {
private final SuperAdminService superAdminService;

    @PostMapping("/api/super-admin")
    public ResponseEntity<UserResponse> createAdmin(
            @Valid @RequestBody CreateAdminRequest request){

        return new ResponseEntity<>(
                superAdminService.createAdmin(request),
                HttpStatus.CREATED
        );
    }

}
