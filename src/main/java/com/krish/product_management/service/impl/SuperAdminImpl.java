package com.krish.product_management.service.impl;

import com.krish.product_management.dto.request.CreateAdminRequest;
import com.krish.product_management.dto.response.UserResponse;
import com.krish.product_management.entity.Role;
import com.krish.product_management.entity.User;
import com.krish.product_management.enums.RoleType;
import com.krish.product_management.exception.ResourceNotFoundException;
import com.krish.product_management.exception.UserAlreadyExistsException;
import com.krish.product_management.repository.RoleRepository;
import com.krish.product_management.repository.UserRepository;
import com.krish.product_management.service.SuperAdminService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SuperAdminImpl implements SuperAdminService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public UserResponse createAdmin(CreateAdminRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException("Email already exists.");
        }


        Role adminRole = roleRepository.findByName(RoleType.ROLE_ADMIN).orElseThrow(() ->
                        new ResourceNotFoundException("ADMIN role not found"));

        User admin = new User();

        admin.setName(request.getName());
        admin.setEmail(request.getEmail());
        admin.setPassword(passwordEncoder.encode(request.getPassword()));

        admin.setRole(adminRole.getName());
        User savedAdmin = userRepository.save(admin);


        return UserResponse.builder()
                .id(savedAdmin.getId())
                .name(savedAdmin.getName())
                .email(savedAdmin.getEmail())
                .role(savedAdmin.getRole().getName().name())
                .build();
    }
}














