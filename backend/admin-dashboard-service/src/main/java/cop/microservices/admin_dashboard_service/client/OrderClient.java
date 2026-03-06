package cop.microservices.admin_dashboard_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import cop.microservices.admin_dashboard_service.dto.OrderStatsDTO;

@FeignClient(name = "order-service")
public interface OrderClient {

    @GetMapping("/api/orders/stats")
    OrderStatsDTO getOrderStats();
}
