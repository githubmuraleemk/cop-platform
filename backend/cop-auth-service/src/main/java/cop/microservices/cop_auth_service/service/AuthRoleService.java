package cop.microservices.cop_auth_service.service;

import java.util.List;

import cop.microservices.cop_auth_service.dto.AuthRoleRequestDto;
import cop.microservices.cop_auth_service.dto.AuthRoleResponseDto;

public interface AuthRoleService {

    AuthRoleResponseDto createRole(AuthRoleRequestDto request);
    AuthRoleResponseDto getRoleById(Integer roleId);
    List<AuthRoleResponseDto> getAllRoles();
    AuthRoleResponseDto updateRole(Integer roleId, AuthRoleRequestDto request);
    void deleteRole(Integer roleId);
}

