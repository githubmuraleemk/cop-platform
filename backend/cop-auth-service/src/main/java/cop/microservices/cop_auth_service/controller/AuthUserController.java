package cop.microservices.cop_auth_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import cop.microservices.cop_auth_service.dto.AuthUserRequestDto;
import cop.microservices.cop_auth_service.dto.AuthUserResponseDto;
import cop.microservices.cop_auth_service.dto.AuthUserUpdateRequestDto;
import cop.microservices.cop_auth_service.dto.AuthUserUpdateResponseDto;
import cop.microservices.cop_auth_service.dto.UsersStatsResponse;
import cop.microservices.cop_auth_service.service.AuthUserService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth/users")
public class AuthUserController {

    private final AuthUserService userService;

    public AuthUserController(AuthUserService userService) {
        this.userService = userService;
    }

    /** CREATE USER */
    @PostMapping
    public ResponseEntity<AuthUserResponseDto> createUser(
            @Valid @RequestBody AuthUserRequestDto request) {
    	
    	return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userService.createUser(request));
    }

    /** GET USER BY ID */
    @GetMapping("/{userId}")
    public ResponseEntity<AuthUserResponseDto> getUserById(
            @PathVariable Integer userId) {

        return ResponseEntity.ok(userService.getUserById(userId));
    }

    /** GET ALL USERS */
    @GetMapping
    public ResponseEntity<List<AuthUserResponseDto>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    /** UPDATE USER */
    @PutMapping("/{userId}")
    public ResponseEntity<AuthUserResponseDto> updateUser(
            @PathVariable Integer userId,
            @Valid @RequestBody AuthUserRequestDto request) {

        return ResponseEntity.ok(userService.updateUser(userId, request));
    }

    /** DELETE USER */
    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable Integer userId) {
        userService.deleteUser(userId);
        return ResponseEntity.noContent().build();
    }
    
    @PutMapping("/update/{id}")
    public ResponseEntity<AuthUserUpdateResponseDto> updateUser(
            @PathVariable Integer id,
            @Valid @RequestBody AuthUserUpdateRequestDto dto) {

        return ResponseEntity.ok(userService.updateUser(id, dto));
    }
    
    @GetMapping("/stats")    
    public UsersStatsResponse getStats() {
    	return userService.getStats();
    }

}

