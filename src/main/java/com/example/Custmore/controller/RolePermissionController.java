package com.example.Custmore.controller;

import com.example.Custmore.dto.RolePermissionRequest;
import com.example.Custmore.entity.RolePermission;
import com.example.Custmore.service.RolePermissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/role-permissions")
@RequiredArgsConstructor
public class RolePermissionController {

    private final RolePermissionService rolePermissionService;

    @GetMapping("/by-role/{roleId}")
    public List<RolePermission> getByRole(@PathVariable Long roleId) {
        return rolePermissionService.getByRole(roleId);
    }

    @GetMapping("/by-permission/{permissionId}")
    public List<RolePermission> getByPermission(@PathVariable Long permissionId) {
        return rolePermissionService.getByPermission(permissionId);
    }

    @PostMapping
    public ResponseEntity<RolePermission> assign(@RequestBody RolePermissionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(rolePermissionService.assign(request));
    }

    @DeleteMapping
    public ResponseEntity<Void> revoke(@RequestParam Long roleId, @RequestParam Long permissionId) {
        rolePermissionService.revoke(roleId, permissionId);
        return ResponseEntity.noContent().build();
    }
}
