package cop.microservices.cop_auth_service.dto;

import java.time.LocalDateTime;
import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class AuthUserResponseDto {

    private Integer authUserId;
    private String username;
    private String userType;
    private String status;
    private LocalDateTime lastLoginAt;
    private Set<String> roles;
    
       
	public AuthUserResponseDto(Integer authUserId, String username, String userType, String status,
			LocalDateTime lastLoginAt, Set<String> roles) {
		super();
		this.authUserId = authUserId;
		this.username = username;
		this.userType = userType;
		this.status = status;
		this.lastLoginAt = lastLoginAt;
		this.roles = roles;
	}
	public Integer getAuthUserId() {
		return authUserId;
	}
	public void setAuthUserId(Integer authUserId) {
		this.authUserId = authUserId;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getUserType() {
		return userType;
	}
	public void setUserType(String userType) {
		this.userType = userType;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public LocalDateTime getLastLoginAt() {
		return lastLoginAt;
	}
	public void setLastLoginAt(LocalDateTime lastLoginAt) {
		this.lastLoginAt = lastLoginAt;
	}
	public Set<String> getRoles() {
		return roles;
	}
	public void setRoles(Set<String> roles) {
		this.roles = roles;
	}
    
    
}

