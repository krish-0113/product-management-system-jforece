package com.krish.product_management.service.impl;

import com.krish.product_management.dto.request.LoginRequest;
import com.krish.product_management.dto.request.RegisterRequest;
import com.krish.product_management.dto.response.AuthResponse;
import com.krish.product_management.dto.response.LoginResponse;
import com.krish.product_management.dto.response.UserResponse;
import com.krish.product_management.entity.Role;
import com.krish.product_management.entity.User;
import com.krish.product_management.enums.RoleType;
import com.krish.product_management.exception.UserAlreadyExistsException;
import com.krish.product_management.exception.ResourceNotFoundException;
import com.krish.product_management.repository.RoleRepository;
import com.krish.product_management.repository.UserRepository;
import com.krish.product_management.security.JwtService;
import com.krish.product_management.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Override
    public AuthResponse register(RegisterRequest request) {

        User existingUser = userRepository.findByEmail(request.getEmail());

        if (existingUser != null) {
            throw new UserAlreadyExistsException("User already exists.");
        }

        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new RuntimeException("Passwords do not match.");
        }

        Role userRole = roleRepository.findByName(RoleType.ROLE_USER)
                .orElseThrow(() ->
                        new ResourceNotFoundException("USER role not found"));

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEnabled(true);
        user.setRole(RoleType.ROLE_USER);

        User savedUser = userRepository.save(user);

        return mapToResponse(savedUser);
    }

    @Override
    public LoginResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()));

        User user = userRepository.findByEmail(request.getEmail());

        if (user == null) {
            throw new ResourceNotFoundException("User not found.");
        }

        String token = jwtService.generateToken(user.getEmail());

        return new LoginResponse(
                token,
                mapToResponse(user)
        );
    }

    private AuthResponse mapToResponse(User user) {

        AuthResponse response = new AuthResponse();

        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole().getName().name());

        return response;
    }

}