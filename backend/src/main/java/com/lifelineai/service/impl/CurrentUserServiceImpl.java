package com.lifelineai.service.impl;

import java.util.UUID;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.lifelineai.exception.BusinessException;
import com.lifelineai.repository.UserRepository;
import com.lifelineai.service.CurrentUserService;

@Service
public class CurrentUserServiceImpl implements CurrentUserService {

    private final UserRepository userRepository;

    public CurrentUserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UUID currentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || authentication.getName() == null) {
            throw new BusinessException("Authenticated user not found");
        }
        return userRepository.findByEmail(authentication.getName())
            .orElseThrow(() -> new BusinessException("Authenticated user not found"))
            .getId();
    }
}
