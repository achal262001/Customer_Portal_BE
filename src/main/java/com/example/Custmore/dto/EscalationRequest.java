package com.example.Custmore.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class EscalationRequest {
    private Long ticketId;
    private Long escalatedById;
    private Long assignedToId;
    private String reason;
    private BigDecimal estimatedTimeHours;
    private LocalDateTime resolvedAt;
}
