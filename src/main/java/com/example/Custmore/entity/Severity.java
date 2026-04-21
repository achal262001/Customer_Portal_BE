package com.example.Custmore.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Entity
@Table(name = "severities")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Severity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "severity_id")
    private Long severityId;

    @Column(name = "level_code", nullable = false, unique = true, length = 10)
    private String levelCode;

    @Column(name = "label", length = 50)
    private String label;

    @JsonIgnore
    @OneToMany(mappedBy = "severity", fetch = FetchType.LAZY)
    private Set<Ticket> tickets = new HashSet<>();
}