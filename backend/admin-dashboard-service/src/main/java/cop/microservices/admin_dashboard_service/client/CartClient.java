package cop.microservices.admin_dashboard_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import cop.microservices.admin_dashboard_service.dto.CartStatsDTO;

@FeignClient(name = "cart-service")
public interface CartClient {

    @GetMapping("/api/cart/stats")
    CartStatsDTO getCartStats();
}
