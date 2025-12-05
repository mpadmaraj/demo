package com.example.demo.user.service.impl;

import com.example.demo.user.dto.UserResponseDto;
import com.example.demo.user.exception.UserNotFoundException;
import com.example.demo.user.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.time.Instant;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {

    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);
    private final RestTemplate restTemplate;
    private final String userApiUrl;

    public UserServiceImpl(RestTemplate restTemplate, @org.springframework.beans.factory.annotation.Value("${user.external.api.url}") String userApiUrl) {
        this.restTemplate = restTemplate;
        this.userApiUrl = userApiUrl;
    }

    @Override
    public UserResponseDto getUserById(Long userId) {
        if (userId == null || userId <= 0) {
            throw new IllegalArgumentException("userId must be positive");
        }

        Map response;
        try {
            response = restTemplate.getForObject(userApiUrl, Map.class, userId);
        } catch (RestClientException e) {
            log.error("Error calling external API for userId={}", userId, e);
            throw new UserNotFoundException(userId);
        }

        if (response == null || !response.containsKey("data")) {
            throw new UserNotFoundException(userId);
        }

        Object dataObj = response.get("data");
        if (!(dataObj instanceof Map)) {
            log.warn("Unexpected data format from external API for userId={}", userId);
            throw new UserNotFoundException(userId);
        }

        Map data = (Map) dataObj;

        Long id = userId;
        String username = safeToString(data.get("username"));
        String email = safeToString(data.get("email"));
        String fullName = safeToString(data.get("fullName"));

        // createdAt/updatedAt optional
        Instant createdAt = parseInstant(data.get("createdAt"));
        Instant updatedAt = parseInstant(data.get("updatedAt"));

        return new UserResponseDto(id, username, email, fullName, createdAt, updatedAt);
    }

    private static String safeToString(Object o) {
        return o == null ? null : o.toString();
    }

    private static Instant parseInstant(Object o) {
        if (o == null) return null;
        try {
            return Instant.parse(o.toString());
        } catch (Exception e) {
            return null;
        }
    }
}
