package com.example.Custmore.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.Map;

@Data
public class TicketGenerationResponse {
    private String title;
    private String description;
    private String priority;
    private String category;

    @JsonProperty("suggested_fields")
    private Map<String, Object> suggestedFields;
}
