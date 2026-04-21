package com.example.Custmore.service;

import com.example.Custmore.dto.TeamMemberRequest;
import com.example.Custmore.entity.Team;
import com.example.Custmore.entity.TeamMember;
import com.example.Custmore.entity.TeamMemberId;
import com.example.Custmore.entity.User;
import com.example.Custmore.repository.TeamMemberRepository;
import com.example.Custmore.repository.TeamRepository;
import com.example.Custmore.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeamMemberService {

    private final TeamMemberRepository teamMemberRepository;
    private final TeamRepository teamRepository;
    private final UserRepository userRepository;

    public List<TeamMember> getByTeam(Long teamId) {
        return teamMemberRepository.findByTeamTeamId(teamId);
    }

    public List<TeamMember> getByUser(Long userId) {
        return teamMemberRepository.findByUserUserId(userId);
    }

    @Transactional
    public TeamMember add(TeamMemberRequest request) {
        Team team = teamRepository.findById(request.getTeamId())
                .orElseThrow(() -> new RuntimeException("Team not found with id: " + request.getTeamId()));
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + request.getUserId()));

        TeamMemberId id = new TeamMemberId(team.getTeamId(), user.getUserId());
        TeamMember member = TeamMember.builder().id(id).team(team).user(user).build();
        return teamMemberRepository.save(member);
    }

    @Transactional
    public void remove(Long teamId, Long userId) {
        teamMemberRepository.deleteByTeamTeamIdAndUserUserId(teamId, userId);
    }
}
