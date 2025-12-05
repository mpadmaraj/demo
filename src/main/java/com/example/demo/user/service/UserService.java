package com.example.demo.user.service;

import com.example.demo.user.dto.UserResponseDto;

public interface UserService {

    /**
     * Get user details for the given id.
     * @param userId id of user (must be positive)
     * @return UserResponseDto
     */
    UserResponseDto getUserById(Long userId);
}
