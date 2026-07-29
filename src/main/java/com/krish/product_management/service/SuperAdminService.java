package com.krish.product_management.service;

import com.krish.product_management.dto.request.CreateAdminRequest;
import com.krish.product_management.dto.response.UserResponse;

public interface SuperAdminService {
    UserResponse createAdmin(CreateAdminRequest request);
}
