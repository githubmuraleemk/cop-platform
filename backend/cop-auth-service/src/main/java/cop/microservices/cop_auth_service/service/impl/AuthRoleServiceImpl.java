package cop.microservices.cop_auth_service.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import cop.microservices.cop_auth_service.dto.AuthRoleRequestDto;
import cop.microservices.cop_auth_service.dto.AuthRoleResponseDto;
import cop.microservices.cop_auth_service.entity.AuthRole;
import cop.microservices.cop_auth_service.repository.AuthRoleRepository;
import cop.microservices.cop_auth_service.service.AuthRoleService;

@Service
public class AuthRoleServiceImpl implements AuthRoleService {

    private final AuthRoleRepository roleRepository;

    public AuthRoleServiceImpl(AuthRoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public AuthRoleResponseDto createRole(AuthRoleRequestDto request) {
        AuthRole role = new AuthRole();
        role.setRoleName(request.getRoleName());

        AuthRole saved = roleRepository.save(role);
        return new AuthRoleResponseDto(saved.getRoleId(), saved.getRoleName());
    }

    @Override
    public AuthRoleResponseDto getRoleById(Integer roleId) {
        AuthRole role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Role not found"));

        return new AuthRoleResponseDto(role.getRoleId(), role.getRoleName());
    }

    @Override
    public List<AuthRoleResponseDto> getAllRoles() {
        return roleRepository.findAll()
                .stream()
                .map(r -> new AuthRoleResponseDto(r.getRoleId(), r.getRoleName()))
                .toList();
    }

    @Override
    public AuthRoleResponseDto updateRole(Integer roleId, AuthRoleRequestDto request) {
        AuthRole role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Role not found"));

        role.setRoleName(request.getRoleName());
        AuthRole updated = roleRepository.save(role);

        return new AuthRoleResponseDto(updated.getRoleId(), updated.getRoleName());
    }

    @Override
    public void deleteRole(Integer roleId) {
        roleRepository.deleteById(roleId);
    }
}

