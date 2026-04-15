package com.example.Custmore.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "clients")
public class Client {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long clientId;

    private String companyName;
    private String contactEmail;
    private String contactPhone;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    // active, inactive
    private String status;

    private String brandingTheme;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
