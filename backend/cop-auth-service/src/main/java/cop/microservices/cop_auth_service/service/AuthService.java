package cop.microservices.cop_auth_service.service;

import java.util.List;

import cop.microservices.cop_auth_service.dto.AuthUserRequestDto;
import cop.microservices.cop_auth_service.dto.AuthUserResponseDto;
import cop.microservices.cop_auth_service.dto.LoginRequestDto;
import cop.microservices.cop_auth_service.dto.LoginResponseDto;
import cop.microservices.cop_auth_service.dto.TokenValidationResponseDto;

public interface AuthService {
	
    LoginResponseDto login(LoginRequestDto request);
    TokenValidationResponseDto validateToken(String token);    
    
}

