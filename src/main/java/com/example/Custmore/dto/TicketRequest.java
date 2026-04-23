package com.example.Custmore.dto;

import lombok.Data;

@Data
public class TicketRequest {
    private String title;
    private String description;

    private Long moduleId;
    private Long environmentId;
    private Long categoryId;
    private Long severityId;
    private Long clientId;
    private Long projectId;
    private Long milestoneId;
    private Long createdById;
    private Long deliverySpocId;
    private Long statusId;
}
