package cop.microservices.cop_auth_service.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor
public class TokenValidationResponseDto {
    private boolean valid;
    private String username;
    private List<String> roles;
	public TokenValidationResponseDto(boolean valid, String username, List<String> roles) {
		super();
		this.valid = valid;
		this.username = username;
		this.roles = roles;
	}
	public boolean isValid() {
		return valid;
	}
	public void setValid(boolean valid) {
		this.valid = valid;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public List<String> getRoles() {
		return roles;
	}
	public void setRoles(List<String> roles) {
		this.roles = roles;
	}
    
    
}

