package com.krish.product_management.service;

import com.krish.product_management.dto.request.UserRequest;
import com.krish.product_management.dto.response.UserResponse;

import java.util.List;

public interface UserService {

    List<UserResponse> getAllUsers();
    UserResponse getUserById(Long id);
    UserResponse updateUser(Long id, UserRequest request);
    void deleteUser(Long id);
    void changeUserRole(Long userId, Long roleId);

}