package com.example.Custmore.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RecentActivityResponse {
    private Long ticketId;
    private String ticketTitle;
    private String action;
    private String performedBy;
    private String timestamp;
}
