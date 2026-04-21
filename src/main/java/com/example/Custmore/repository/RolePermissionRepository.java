package com.example.Custmore.repository;

import com.example.Custmore.entity.RolePermission;
import com.example.Custmore.entity.RolePermissionId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RolePermissionRepository extends JpaRepository<RolePermission, RolePermissionId> {
    List<RolePermission> findByRoleRoleId(Long roleId);
    List<RolePermission> findByPermissionPermissionId(Long permissionId);
    void deleteByRoleRoleIdAndPermissionPermissionId(Long roleId, Long permissionId);
}
