package cop.microservices.cop_auth_service.service;

import java.util.List;

import cop.microservices.cop_auth_service.dto.AuthUserRequestDto;
import cop.microservices.cop_auth_service.dto.AuthUserResponseDto;
import cop.microservices.cop_auth_service.dto.AuthUserUpdateRequestDto;
import cop.microservices.cop_auth_service.dto.AuthUserUpdateResponseDto;
import cop.microservices.cop_auth_service.dto.UsersStatsResponse;

public interface AuthUserService {

    AuthUserResponseDto createUser(AuthUserRequestDto request);
    AuthUserResponseDto getUserById(Integer userId);
    List<AuthUserResponseDto> getAllUsers();
    AuthUserResponseDto updateUser(Integer userId, AuthUserRequestDto request);
    void deleteUser(Integer userId);
    AuthUserUpdateResponseDto updateUser(
            Integer userId,
            AuthUserUpdateRequestDto dto);
    UsersStatsResponse getStats();
}

