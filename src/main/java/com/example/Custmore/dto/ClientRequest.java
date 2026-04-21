package com.example.Custmore.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class ClientRequest {
    private String name;
    private String email;
    private LocalDate dateOfJoining;
    private Boolean isActive;
}
