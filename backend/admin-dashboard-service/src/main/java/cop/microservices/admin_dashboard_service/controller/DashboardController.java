package cop.microservices.admin_dashboard_service.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cop.microservices.admin_dashboard_service.dto.DashboardStatsDTO;
import cop.microservices.admin_dashboard_service.service.DashboardAggregatorService;

@RestController
@RequestMapping("/api/admin/dashboard")
//@CrossOrigin(origins="http://localhost:4200")
public class DashboardController {

    private final DashboardAggregatorService service;

    public DashboardController(DashboardAggregatorService service) {
        this.service = service;
    }

    @GetMapping("/stats")
    public DashboardStatsDTO getStats() {
        return service.getDashboardStats();
    }
}
