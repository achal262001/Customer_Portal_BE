package com.example.Custmore.service;

import com.example.Custmore.dto.TicketGenerationRequest;
import com.example.Custmore.dto.TicketGenerationResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
@Slf4j
public class TicketGenerationService {

    private final RestTemplate restTemplate;

    @Value("${llm.service.url:http://localhost:8000}")
    private String llmServiceUrl;

    public TicketGenerationResponse generate(TicketGenerationRequest request) {
        String url = llmServiceUrl + "/generate-ticket";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<TicketGenerationRequest> entity = new HttpEntity<>(request, headers);

        try {
            String preview = request.getDescription().length() > 50
                    ? request.getDescription().substring(0, 50) + "…"
                    : request.getDescription();
            log.info("Calling LLM service [{}] for: {}", url, preview);
            ResponseEntity<TicketGenerationResponse> response = restTemplate.exchange(
                    url, HttpMethod.POST, entity, TicketGenerationResponse.class);
            log.info("LLM service responded with status: {}", response.getStatusCode());
            return response.getBody();
        } catch (RestClientException ex) {
            log.error("LLM service call failed: {}", ex.getMessage());
            throw new RuntimeException("LLM service unavailable: " + ex.getMessage(), ex);
        }
    }
}
