package com.example.Custmore.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ProjectRequest {
    private String title;
    private Long clientId;
    private Long leadUserId;
    private Long statusId;
    private BigDecimal progressPercentage;
    private LocalDate dateOfCreation;
}
