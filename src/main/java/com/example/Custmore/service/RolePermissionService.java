package com.example.Custmore.service;

import com.example.Custmore.dto.RolePermissionRequest;
import com.example.Custmore.entity.Permission;
import com.example.Custmore.entity.Role;
import com.example.Custmore.entity.RolePermission;
import com.example.Custmore.entity.RolePermissionId;
import com.example.Custmore.repository.PermissionRepository;
import com.example.Custmore.repository.RolePermissionRepository;
import com.example.Custmore.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RolePermissionService {

    private final RolePermissionRepository rolePermissionRepository;
    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;

    public List<RolePermission> getByRole(Long roleId) {
        return rolePermissionRepository.findByRoleRoleId(roleId);
    }

    public List<RolePermission> getByPermission(Long permissionId) {
        return rolePermissionRepository.findByPermissionPermissionId(permissionId);
    }

    @Transactional
    public RolePermission assign(RolePermissionRequest request) {
        Role role = roleRepository.findById(request.getRoleId())
                .orElseThrow(() -> new RuntimeException("Role not found with id: " + request.getRoleId()));
        Permission permission = permissionRepository.findById(request.getPermissionId())
                .orElseThrow(() -> new RuntimeException("Permission not found with id: " + request.getPermissionId()));

        RolePermissionId id = new RolePermissionId(role.getRoleId(), permission.getPermissionId());
        RolePermission rp = RolePermission.builder().id(id).role(role).permission(permission).build();
        return rolePermissionRepository.save(rp);
    }

    @Transactional
    public void revoke(Long roleId, Long permissionId) {
        rolePermissionRepository.deleteByRoleRoleIdAndPermissionPermissionId(roleId, permissionId);
    }
}
