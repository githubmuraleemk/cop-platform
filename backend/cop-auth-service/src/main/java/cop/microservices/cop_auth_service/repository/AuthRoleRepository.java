package cop.microservices.cop_auth_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import cop.microservices.cop_auth_service.entity.AuthRole;

public interface AuthRoleRepository extends JpaRepository<AuthRole, Integer> {
	Optional<AuthRole> findByRoleName(String roleName);
}

