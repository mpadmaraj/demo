package com.example.demo.external;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.Map;

@Service
public class ExternalApiService {

    private final RestTemplate restTemplate;

    public ExternalApiService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /**
     * Call external API and return the "data" element from the verbose JSON response.
     * If the response doesn't include a data element, returns an empty map.
     */
    public Object fetchDataForUserId(String userId) {
        // Adjust the external endpoint path as required. Using /users/{id} by default.
        String url = "https://www.example.com/users/{id}";

        // We expect a verbose JSON object; map it to a generic Map
        Map response = restTemplate.getForObject(url, Map.class, userId);
        if (response == null) {
            return Collections.emptyMap();
        }

        Object data = response.get("data");
        if (data == null) {
            return Collections.emptyMap();
        }
        return data;
    }
}
