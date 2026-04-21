package com.example.Custmore.repository;

import com.example.Custmore.entity.TeamMember;
import com.example.Custmore.entity.TeamMemberId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeamMemberRepository extends JpaRepository<TeamMember, TeamMemberId> {
    List<TeamMember> findByTeamTeamId(Long teamId);
    List<TeamMember> findByUserUserId(Long userId);
    void deleteByTeamTeamIdAndUserUserId(Long teamId, Long userId);
}
