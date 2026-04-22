package com.example.Custmore.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class NotificationResponse {
    private Long notificationId;
    private String type;
    private String message;
    private String referenceId;
    private boolean read;
    private String createdAt;
}
