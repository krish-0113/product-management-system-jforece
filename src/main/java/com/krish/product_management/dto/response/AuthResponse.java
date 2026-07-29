package com.krish.product_management.dto.response;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class AuthResponse {
    private Long id;
    private String name;
    private String email;
    private String role;


}
