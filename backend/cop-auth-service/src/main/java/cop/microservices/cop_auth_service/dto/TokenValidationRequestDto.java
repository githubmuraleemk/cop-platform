package cop.microservices.cop_auth_service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class TokenValidationRequestDto {
    private String token;

	public TokenValidationRequestDto(String token) {
		super();
		this.token = token;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}
    
    
}

