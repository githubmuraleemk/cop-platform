package cop.microservices.cop_auth_service.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cop.microservices.cop_auth_service.dto.LoginRequestDto;
import cop.microservices.cop_auth_service.dto.LoginResponseDto;
import cop.microservices.cop_auth_service.dto.TokenValidationRequestDto;
import cop.microservices.cop_auth_service.dto.TokenValidationResponseDto;
import cop.microservices.cop_auth_service.security.JwtTokenProvider;
import cop.microservices.cop_auth_service.service.AuthService;
import io.jsonwebtoken.Claims;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtTokenProvider jwtTokenProvider;

    /*public AuthController(AuthService authService) {
        this.authService = authService;
    }*/
    
    public AuthController(AuthService authService, JwtTokenProvider jwtTokenProvider) {
        this.authService = authService;
        this.jwtTokenProvider = jwtTokenProvider;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(
            @Valid @RequestBody LoginRequestDto request) {
        return ResponseEntity.ok(authService.login(request));
    }

    /*
    @PostMapping("/validate")
    public ResponseEntity<TokenValidationResponseDto> validate(
            @RequestBody TokenValidationRequestDto request) {
        return ResponseEntity.ok(authService.validateToken(request.getToken()));
    }
    */
    @GetMapping("/validate")
    public ResponseEntity<?> validateToken(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        Claims claims = jwtTokenProvider.validateToken(token);

        return ResponseEntity.ok(Map.of(
            "username", claims.getSubject(),
            "roles", claims.get("roles"),
            "userId", claims.get("userId")
        ));
    }

}

