package com.example.demo.user.service;

import com.example.demo.user.dto.UserResponseDto;
import com.example.demo.user.exception.UserNotFoundException;
import com.example.demo.user.service.impl.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

class UserServiceImplTest {

    private RestTemplate restTemplate;
    private UserServiceImpl userService;

    @BeforeEach
    void setUp() {
        restTemplate = Mockito.mock(RestTemplate.class);
        userService = new UserServiceImpl(restTemplate);
    }

    @Test
    void getUserById_found_returnsDto() {
        Map<String, Object> data = new HashMap<>();
        data.put("username", "alice");
        data.put("email", "alice@example.com");
        data.put("fullName", "Alice Example");

        Map<String, Object> response = new HashMap<>();
        response.put("data", data);

        when(restTemplate.getForObject(any(String.class), eq(Map.class), any(Object.class))).thenReturn(response);

        UserResponseDto dto = userService.getUserById(1L);

        assertNotNull(dto);
        assertEquals(1L, dto.getId());
        assertEquals("alice", dto.getUsername());
        assertEquals("alice@example.com", dto.getEmail());
    }

    @Test
    void getUserById_notFound_throws() {
        when(restTemplate.getForObject(any(String.class), eq(Map.class), any(Object.class))).thenReturn(null);

        assertThrows(UserNotFoundException.class, () -> userService.getUserById(2L));
    }
}
