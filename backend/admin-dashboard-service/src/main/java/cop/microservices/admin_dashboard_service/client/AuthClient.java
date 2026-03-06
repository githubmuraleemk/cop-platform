package cop.microservices.admin_dashboard_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import cop.microservices.admin_dashboard_service.dto.AuthUserStatsDTO;

@FeignClient(name = "cop-auth-service")
public interface AuthClient {

    @GetMapping("/auth/users/stats")
    AuthUserStatsDTO getUserStats();
}
