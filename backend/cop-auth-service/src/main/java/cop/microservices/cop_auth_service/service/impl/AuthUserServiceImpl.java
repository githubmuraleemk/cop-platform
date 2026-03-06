package cop.microservices.cop_auth_service.service.impl;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cop.microservices.cop_auth_service.dto.AuthUserRequestDto;
import cop.microservices.cop_auth_service.dto.AuthUserResponseDto;
import cop.microservices.cop_auth_service.dto.AuthUserUpdateRequestDto;
import cop.microservices.cop_auth_service.dto.AuthUserUpdateResponseDto;
import cop.microservices.cop_auth_service.dto.UsersStatsResponse;
import cop.microservices.cop_auth_service.entity.AuthRole;
import cop.microservices.cop_auth_service.entity.AuthUser;
import cop.microservices.cop_auth_service.repository.AuthRoleRepository;
import cop.microservices.cop_auth_service.repository.AuthUserRepository;
import cop.microservices.cop_auth_service.service.AuthUserService;

@Service
public class AuthUserServiceImpl implements AuthUserService {

    private final AuthUserRepository userRepository;
    private final AuthRoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthUserServiceImpl(AuthUserRepository userRepository,
                               AuthRoleRepository roleRepository,
                               PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public AuthUserResponseDto createUser(AuthUserRequestDto request) {

        Set<AuthRole> roles = roleRepository.findAllById(request.getRoleIds())
                .stream()
                .collect(Collectors.toSet());

        AuthUser user = new AuthUser();
        user.setUsername(request.getUsername());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setUserType(request.getUserType());
        user.setStatus(request.getStatus());
        user.setRoles(roles);

        AuthUser saved = userRepository.save(user);
        return mapToResponse(saved);
    }

    @Override
    public AuthUserResponseDto getUserById(Integer userId) {
        AuthUser user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return mapToResponse(user);
    }

    @Override
    public java.util.List<AuthUserResponseDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public AuthUserResponseDto updateUser(Integer userId, AuthUserRequestDto request) {

        AuthUser user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setUsername(request.getUsername());
        user.setUserType(request.getUserType());
        user.setStatus(request.getStatus());

        if (request.getPassword() != null) {
            user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        }

        Set<AuthRole> roles = roleRepository.findAllById(request.getRoleIds())
                .stream()
                .collect(Collectors.toSet());

        user.setRoles(roles);

        return mapToResponse(userRepository.save(user));
    }

    @Override
    public void deleteUser(Integer userId) {
        userRepository.deleteById(userId);
    }

    private AuthUserResponseDto mapToResponse(AuthUser user) {
        return new AuthUserResponseDto(
                user.getAuthUserId(),
                user.getUsername(),
                user.getUserType(),
                user.getStatus(),
                user.getLastLoginAt(),
                user.getRoles()
                    .stream()
                    .map(AuthRole::getRoleName)
                    .collect(Collectors.toSet())
        );
    }
    
    @Override
    @Transactional
    public AuthUserUpdateResponseDto updateUser(
            Integer userId,
            AuthUserUpdateRequestDto dto) {

        AuthUser user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("Auth user not found"));

        // Update simple fields
        user.setUserType(dto.getUserType());
        user.setStatus(dto.getStatus());

        // Update roles
        Set<AuthRole> roles = roleRepository.findAllById(dto.getRoleIds())
            .stream()
            .collect(Collectors.toSet());

        user.setRoles(roles);

        userRepository.save(user);

        return mapToUpdateResponse(user);
    }
    
    private AuthUserUpdateResponseDto mapToUpdateResponse(AuthUser user) {
        AuthUserUpdateResponseDto res = new AuthUserUpdateResponseDto();
        res.setAuthUserId(user.getAuthUserId());
        res.setUsername(user.getUsername());
        res.setUserType(user.getUserType());
        res.setStatus(user.getStatus());
        res.setRoles(
            user.getRoles()
                .stream()
                .map(AuthRole::getRoleName)
                .collect(Collectors.toSet())
        );
        return res;
    }
    
    @Override
    public UsersStatsResponse getStats() {
    	long totalUsers = userRepository.count();
    	long activeUsers = userRepository.countByStatus("ACTIVE");
    	return new UsersStatsResponse(totalUsers, activeUsers);
    }

}




