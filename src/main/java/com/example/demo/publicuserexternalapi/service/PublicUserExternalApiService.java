package com.example.demo.publicuserexternalapi.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;
import java.util.Optional;

@Service
public class PublicUserExternalApiService {

    private final RestTemplate restTemplate;

    public PublicUserExternalApiService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /**
     * Calls external API at https://www.example.com and extracts the "data" element.
     * Returns Optional.empty() when the API doesn't include a data element or returns null.
     */
    public Optional<Object> getUserById(Long userId) {
        String url = "https://www.example.com/users/{id}";

        Map response = restTemplate.getForObject(url, Map.class, userId);
        if (response == null) {
            return Optional.empty();
        }

        Object data = response.get("data");
        return Optional.ofNullable(data);
    }
}
