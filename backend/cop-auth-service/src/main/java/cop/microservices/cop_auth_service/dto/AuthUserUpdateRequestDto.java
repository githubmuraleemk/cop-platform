package cop.microservices.cop_auth_service.dto;

import jakarta.validation.constraints.NotNull;
import java.util.Set;

public class AuthUserUpdateRequestDto {

    @NotNull
    private String userType;

    @NotNull
    private String status;

    @NotNull
    private Set<Integer> roleIds;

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

	public Set<Integer> getRoleIds() {
		return roleIds;
	}

	public void setRoleIds(Set<Integer> roleIds) {
		this.roleIds = roleIds;
	}

    
}

