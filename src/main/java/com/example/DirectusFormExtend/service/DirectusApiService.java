package com.example.DirectusFormExtend.service;

import com.example.DirectusFormExtend.config.RestTemplateConfig;
import com.example.DirectusFormExtend.dto.DirectusResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


@Service
public class DirectusApiService {

    @Value("${directus.api.url}")
    private String directusApiUrl;

    @Value("${directus.api.token}")
    private String directusApiToken;

    private final RestTemplate restTemplate;

    @Autowired
    public DirectusApiService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public DirectusResponseDto getNewFormData() {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(directusApiToken);

        HttpEntity<String> entity = new HttpEntity<>(headers);

        // You'll need to define a query to get only new, unprocessed data.
        // A common approach is to use a flag field in your Directus collection.
        // Example: ?filter[status][_eq]=unprocessed
        String apiUrl = directusApiUrl + "/items/JobDemandForm?filter[status][_eq]=draft";

        ResponseEntity<DirectusResponseDto> response = restTemplate.exchange(
                apiUrl,
                HttpMethod.GET,
                entity,
                DirectusResponseDto.class
        );

        return response.getBody();
    }

    public void markAsProcessed(int id) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(directusApiToken);
        headers.set("Content-Type", "application/json");

        String updateUrl = directusApiUrl + "/items/JobDemandForm/" + id;
        String requestBody = "{\"status\": \"published\"}"; // Changed from 'processed' to 'published' as per your schema

        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);

        restTemplate.patchForObject(updateUrl, entity, Void.class);
    }
}
