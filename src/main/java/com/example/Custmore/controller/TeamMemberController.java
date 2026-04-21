package com.example.Custmore.controller;

import com.example.Custmore.dto.TeamMemberRequest;
import com.example.Custmore.entity.TeamMember;
import com.example.Custmore.service.TeamMemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/team-members")
@RequiredArgsConstructor
public class TeamMemberController {

    private final TeamMemberService teamMemberService;

    @GetMapping("/by-team/{teamId}")
    public List<TeamMember> getByTeam(@PathVariable Long teamId) {
        return teamMemberService.getByTeam(teamId);
    }

    @GetMapping("/by-user/{userId}")
    public List<TeamMember> getByUser(@PathVariable Long userId) {
        return teamMemberService.getByUser(userId);
    }

    @PostMapping
    public ResponseEntity<TeamMember> add(@RequestBody TeamMemberRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(teamMemberService.add(request));
    }

    @DeleteMapping
    public ResponseEntity<Void> remove(@RequestParam Long teamId, @RequestParam Long userId) {
        teamMemberService.remove(teamId, userId);
        return ResponseEntity.noContent().build();
    }
}
