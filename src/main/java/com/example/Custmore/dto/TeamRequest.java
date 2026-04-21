package com.example.Custmore.dto;

import lombok.Data;

@Data
public class TeamRequest {
    private String name;
    private Long leadUserId;
    private Long departmentId;
    private Long clientId;
}
