package com.example.Custmore.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class TicketAssignmentRequest {
    private Long ticketId;
    private Long assignedById;
    private Long assignedToId;
    private LocalDateTime dateOfAssignment;
    private Boolean isCurrent;
}
