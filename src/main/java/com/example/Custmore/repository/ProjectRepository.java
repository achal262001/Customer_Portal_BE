package com.example.Custmore.repository;

import com.example.Custmore.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    List<Project> findByClientClientId(Long clientId);
    java.util.Optional<Project> findByTitleIgnoreCase(String title);
    List<Project> findByLeadUserUserId(Long userId);
    List<Project> findByStatusStatusId(Long statusId);
}
