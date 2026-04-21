package com.example.Custmore.repository;

import com.example.Custmore.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    List<User> findByIsActive(Boolean isActive);
    List<User> findByRoleRoleId(Long roleId);
}
