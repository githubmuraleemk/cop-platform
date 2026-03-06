package cop.microservices.cop_auth_service.service.impl;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import cop.microservices.cop_auth_service.dto.AuthRoleRequestDto;
import cop.microservices.cop_auth_service.dto.AuthRoleResponseDto;
import cop.microservices.cop_auth_service.dto.LoginRequestDto;
import cop.microservices.cop_auth_service.dto.LoginResponseDto;
import cop.microservices.cop_auth_service.dto.TokenValidationResponseDto;
import cop.microservices.cop_auth_service.entity.AuthRole;
import cop.microservices.cop_auth_service.entity.AuthUser;
import cop.microservices.cop_auth_service.exception.InvalidCredentialsException;
import cop.microservices.cop_auth_service.repository.AuthUserRepository;
import cop.microservices.cop_auth_service.security.JwtTokenProvider;
import cop.microservices.cop_auth_service.service.AuthService;
import io.jsonwebtoken.Claims;

@Service
public class AuthServiceImpl implements AuthService {

    private final AuthUserRepository userRepository;
    private final JwtTokenProvider jwtProvider;
    private final PasswordEncoder passwordEncoder;

    public AuthServiceImpl(AuthUserRepository userRepository,
                           JwtTokenProvider jwtProvider,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.jwtProvider = jwtProvider;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public LoginResponseDto login(LoginRequestDto request) {

        AuthUser user = userRepository
                .findByUsernameAndStatus(request.getUsername(), "ACTIVE")
                .orElseThrow(() -> new InvalidCredentialsException("Invalid username/password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new InvalidCredentialsException("Invalid username/password");
        }

        String token = jwtProvider.generateToken(user);

        return new LoginResponseDto(
                token,
                "Bearer",
                3600,
                user.getRoles().stream().map(AuthRole::getRoleName).toList()
        );
    }

    @Override
    public TokenValidationResponseDto validateToken(String token) {
        Claims claims = jwtProvider.validateToken(token);

        return new TokenValidationResponseDto(
                true,
                claims.getSubject(),
                claims.get("roles", List.class)
        );
    }    
    
}

