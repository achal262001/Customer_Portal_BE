package com.example.Custmore.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class MilestoneRequest {
    private Long projectId;
    private String title;
    private String description;
    private LocalDate dueDate;
    private LocalDateTime completedAt;
}
