package com.krish.product_management.dto.response;


import com.krish.product_management.dto.response.UserResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponse {

    private String token;
    private UserResponse user;

    public LoginResponse(String token, AuthResponse authResponse) {
    }
}