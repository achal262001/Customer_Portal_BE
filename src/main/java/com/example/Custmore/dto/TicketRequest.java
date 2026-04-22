package com.example.Custmore.dto;

import lombok.Data;

@Data
public class TicketRequest {
    private String title;
    private String description;

    // Accept either ID or name — service resolves ID first, then falls back to name
    private Long moduleId;
    private String module;

    private Long environmentId;
    private String environment;

    private Long categoryId;
    private String category;

    private Long severityId;
    private String severity;

    private Long clientId;
    private String client;

    private Long projectId;
    private String project;

    private Long milestoneId;
    private Long createdById;
    private Long deliverySpocId;

    private Long statusId;
    private String status;
}
