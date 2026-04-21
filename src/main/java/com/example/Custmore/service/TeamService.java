package com.example.Custmore.service;

import com.example.Custmore.dto.TeamRequest;
import com.example.Custmore.entity.Client;
import com.example.Custmore.entity.Department;
import com.example.Custmore.entity.Team;
import com.example.Custmore.entity.User;
import com.example.Custmore.repository.ClientRepository;
import com.example.Custmore.repository.DepartmentRepository;
import com.example.Custmore.repository.TeamRepository;
import com.example.Custmore.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeamService {

    private final TeamRepository teamRepository;
    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;
    private final ClientRepository clientRepository;

    public List<Team> getAll() {
        return teamRepository.findAll();
    }

    public Team getById(Long id) {
        return teamRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Team not found with id: " + id));
    }

    public List<Team> getByClient(Long clientId) {
        return teamRepository.findByClientClientId(clientId);
    }

    public List<Team> getByDepartment(Long departmentId) {
        return teamRepository.findByDepartmentDepartmentId(departmentId);
    }

    @Transactional
    public Team create(TeamRequest request) {
        User leadUser = userRepository.findById(request.getLeadUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + request.getLeadUserId()));
        Department department = departmentRepository.findById(request.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + request.getDepartmentId()));

        Team.TeamBuilder builder = Team.builder()
                .name(request.getName())
                .leadUser(leadUser)
                .department(department);

        if (request.getClientId() != null) {
            Client client = clientRepository.findById(request.getClientId())
                    .orElseThrow(() -> new RuntimeException("Client not found with id: " + request.getClientId()));
            builder.client(client);
        }

        return teamRepository.save(builder.build());
    }

    @Transactional
    public Team update(Long id, TeamRequest request) {
        Team team = getById(id);
        if (request.getName() != null) team.setName(request.getName());
        if (request.getLeadUserId() != null) {
            team.setLeadUser(userRepository.findById(request.getLeadUserId())
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + request.getLeadUserId())));
        }
        if (request.getDepartmentId() != null) {
            team.setDepartment(departmentRepository.findById(request.getDepartmentId())
                    .orElseThrow(() -> new RuntimeException("Department not found with id: " + request.getDepartmentId())));
        }
        if (request.getClientId() != null) {
            team.setClient(clientRepository.findById(request.getClientId())
                    .orElseThrow(() -> new RuntimeException("Client not found with id: " + request.getClientId())));
        }
        return teamRepository.save(team);
    }

    public void delete(Long id) {
        teamRepository.deleteById(id);
    }
}
