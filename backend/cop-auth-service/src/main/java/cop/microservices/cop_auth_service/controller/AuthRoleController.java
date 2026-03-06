package cop.microservices.cop_auth_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cop.microservices.cop_auth_service.dto.AuthRoleRequestDto;
import cop.microservices.cop_auth_service.dto.AuthRoleResponseDto;
import cop.microservices.cop_auth_service.service.AuthRoleService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth/roles")
public class AuthRoleController {

    private final AuthRoleService roleService;

    public AuthRoleController(AuthRoleService roleService) {
        this.roleService = roleService;
    }

    /** CREATE ROLE */
    @PostMapping
    public ResponseEntity<AuthRoleResponseDto> createRole(
            @Valid @RequestBody AuthRoleRequestDto request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(roleService.createRole(request));
    }

    /** GET ROLE BY ID */
    @GetMapping("/{roleId}")
    public ResponseEntity<AuthRoleResponseDto> getRoleById(
            @PathVariable Integer roleId) {

        return ResponseEntity.ok(roleService.getRoleById(roleId));
    }

    /** GET ALL ROLES */
    @GetMapping
    public ResponseEntity<List<AuthRoleResponseDto>> getAllRoles() {
        return ResponseEntity.ok(roleService.getAllRoles());
    }

    /** UPDATE ROLE */
    @PutMapping("/{roleId}")
    public ResponseEntity<AuthRoleResponseDto> updateRole(
            @PathVariable Integer roleId,
            @Valid @RequestBody AuthRoleRequestDto request) {

        return ResponseEntity.ok(roleService.updateRole(roleId, request));
    }

    /** DELETE ROLE */
    @DeleteMapping("/{roleId}")
    public ResponseEntity<Void> deleteRole(@PathVariable Integer roleId) {
        roleService.deleteRole(roleId);
        return ResponseEntity.noContent().build();
    }
}

