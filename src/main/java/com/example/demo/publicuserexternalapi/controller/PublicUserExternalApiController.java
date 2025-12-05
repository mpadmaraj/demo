package com.example.demo.publicuserexternalapi.controller;

import com.example.demo.publicuserexternalapi.service.PublicUserExternalApiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class PublicUserExternalApiController {

    private final PublicUserExternalApiService service;

    public PublicUserExternalApiController(PublicUserExternalApiService service) {
        this.service = service;
    }

    @GetMapping("/{userId}")
    public ResponseEntity<Object> getUser(@PathVariable("userId") Long userId) {
        return service.getUserById(userId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
