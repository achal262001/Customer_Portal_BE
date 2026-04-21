package com.example.Custmore.service;

import com.example.Custmore.dto.UserRequest;
import com.example.Custmore.entity.Role;
import com.example.Custmore.entity.User;
import com.example.Custmore.repository.RoleRepository;
import com.example.Custmore.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public List<User> getAll() {
        return userRepository.findAll();
    }

    public User getById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    public List<User> getByRole(Long roleId) {
        return userRepository.findByRoleRoleId(roleId);
    }

    public List<User> getActive() {
        return userRepository.findByIsActive(true);
    }

    @Transactional
    public User create(UserRequest request) {
        Role role = roleRepository.findById(request.getRoleId())
                .orElseThrow(() -> new RuntimeException("Role not found with id: " + request.getRoleId()));

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .passwordHash(passwordEncoder.encode(request.getPasswordHash()))
                .role(role)
                .isActive(request.getIsActive() != null ? request.getIsActive() : true)
                .build();
        return userRepository.save(user);
    }

    @Transactional
    public User update(Long id, UserRequest request) {
        User user = getById(id);
        if (request.getName() != null) user.setName(request.getName());
        if (request.getEmail() != null) user.setEmail(request.getEmail());
        if (request.getPasswordHash() != null) user.setPasswordHash(passwordEncoder.encode(request.getPasswordHash()));
        if (request.getIsActive() != null) user.setIsActive(request.getIsActive());
        if (request.getRoleId() != null) {
            Role role = roleRepository.findById(request.getRoleId())
                    .orElseThrow(() -> new RuntimeException("Role not found with id: " + request.getRoleId()));
            user.setRole(role);
        }
        return userRepository.save(user);
    }

    public void delete(Long id) {
        userRepository.deleteById(id);
    }
}
