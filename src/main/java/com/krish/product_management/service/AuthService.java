package com.krish.product_management.service;

import com.krish.product_management.dto.request.LoginRequest;
import com.krish.product_management.dto.request.RegisterRequest;
import com.krish.product_management.dto.response.AuthResponse;
import com.krish.product_management.dto.response.LoginResponse;
import com.krish.product_management.dto.response.UserResponse;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

}