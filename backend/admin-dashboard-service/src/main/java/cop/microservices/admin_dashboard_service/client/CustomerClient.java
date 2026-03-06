package cop.microservices.admin_dashboard_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import cop.microservices.admin_dashboard_service.dto.CustomerStatsDTO;

@FeignClient(name = "customer-service")
public interface CustomerClient {

    @GetMapping("/api/customers/stats")
    CustomerStatsDTO getCustomerStats();
}
