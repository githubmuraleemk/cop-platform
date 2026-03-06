package cop.microservices.cop_auth_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import cop.microservices.cop_auth_service.entity.AuthUser;

public interface AuthUserRepository extends JpaRepository<AuthUser, Integer> {
    Optional<AuthUser> findByUsernameAndStatus(String username, String status);
    Optional<AuthUser> findByUsername(String username); 
    long countByStatus(String status);
}

