package com.example.Custmore.repository;

import com.example.Custmore.entity.Severity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SeverityRepository extends JpaRepository<Severity, Long> {
    Optional<Severity> findByLevelCode(String levelCode);
    Optional<Severity> findByLabelIgnoreCase(String label);
}
