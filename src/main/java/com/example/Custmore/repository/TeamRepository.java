package com.example.Custmore.repository;

import com.example.Custmore.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long> {
    List<Team> findByClientClientId(Long clientId);
    List<Team> findByDepartmentDepartmentId(Long departmentId);
    List<Team> findByLeadUserUserId(Long userId);
}
