package cop.microservices.admin_dashboard_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import cop.microservices.admin_dashboard_service.dto.ProductStatsDTO;
import cop.microservices.admin_dashboard_service.dto.ProductTypeStatsDTO;

@FeignClient(name = "product-service")
public interface ProductClient {

    @GetMapping("/api/products/stats")
    ProductStatsDTO getProductStats();

    @GetMapping("/api/producttype/stats")
    ProductTypeStatsDTO getProductTypeStats();
}
