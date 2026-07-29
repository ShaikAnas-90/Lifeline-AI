package com.lifelineai.service.impl;

import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.UUID;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lifelineai.dto.auth.AuthResponse;
import com.lifelineai.dto.auth.LoginRequest;
import com.lifelineai.dto.auth.RegisterRequest;
import com.lifelineai.exception.BusinessException;
import com.lifelineai.mapper.AuthMapper;
import com.lifelineai.model.entity.Role;
import com.lifelineai.model.entity.User;
import com.lifelineai.repository.RoleRepository;
import com.lifelineai.repository.UserRepository;
import com.lifelineai.service.AuthService;
import com.lifelineai.security.JwtService;

@Service
@Transactional
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthServiceImpl(UserRepository userRepository,
                           RoleRepository roleRepository,
                           PasswordEncoder passwordEncoder,
                           JwtService jwtService) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Override
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("Email is already registered");
        }
        if (request.getPhoneNumber() != null && userRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new BusinessException("Phone number is already registered");
        }

        Role userRole = roleRepository.findByName("USER")
            .orElseThrow(() -> new BusinessException("Default USER role is missing"));

        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setStatus("ACTIVE");
        user.setLastLoginAt(OffsetDateTime.now());
        user.setCreatedAt(OffsetDateTime.now());
        user.setUpdatedAt(OffsetDateTime.now());
        user.setRoles(new HashSet<>());
        user.getRoles().add(userRole);

        User savedUser = userRepository.save(user);
        String accessToken = jwtService.generateAccessToken(savedUser);
        String refreshToken = jwtService.generateRefreshToken(savedUser);
        return AuthMapper.toAuthResponse(savedUser, accessToken, refreshToken, jwtService.getAccessTokenValiditySeconds());
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
            .orElseThrow(() -> new BusinessException("Invalid email or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new BusinessException("Invalid email or password");
        }

        user.setLastLoginAt(OffsetDateTime.now());
        user.setUpdatedAt(OffsetDateTime.now());
        userRepository.save(user);

        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);
        return AuthMapper.toAuthResponse(user, accessToken, refreshToken, jwtService.getAccessTokenValiditySeconds());
    }

    @Override
    public AuthResponse refresh(String refreshToken) {
        if (!jwtService.isRefreshToken(refreshToken) || jwtService.isTokenExpired(refreshToken)) {
            throw new BusinessException("Invalid or expired refresh token");
        }

        UUID userId;
        try {
            userId = UUID.fromString(jwtService.extractSubject(refreshToken));
        } catch (IllegalArgumentException exception) {
            throw new BusinessException("Invalid refresh token subject");
        }

        User user = userRepository.findById(userId)
            .orElseThrow(() -> new BusinessException("User not found for refresh token"));

        String accessToken = jwtService.generateAccessToken(user);
        String rotatedRefreshToken = jwtService.generateRefreshToken(user);
        return AuthMapper.toAuthResponse(user, accessToken, rotatedRefreshToken, jwtService.getAccessTokenValiditySeconds());
    }
}
