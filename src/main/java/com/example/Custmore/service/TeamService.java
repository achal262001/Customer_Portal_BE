package com.example.Custmore.service;

import com.example.Custmore.entity.Team;
import java.util.List;
import java.util.Optional;

public interface TeamService {
    Team saveTeam(Team team);
    Optional<Team> getTeamById(Long id);
    List<Team> getAllTeams();
    void deleteTeam(Long id);
}
