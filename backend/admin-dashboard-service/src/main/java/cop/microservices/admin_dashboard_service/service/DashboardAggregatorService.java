package cop.microservices.admin_dashboard_service.service;

import org.springframework.stereotype.Service;

import cop.microservices.admin_dashboard_service.client.AuthClient;
import cop.microservices.admin_dashboard_service.client.CartClient;
import cop.microservices.admin_dashboard_service.client.CustomerClient;
import cop.microservices.admin_dashboard_service.client.OrderClient;
import cop.microservices.admin_dashboard_service.client.ProductClient;
import cop.microservices.admin_dashboard_service.dto.DashboardStatsDTO;

@Service
public class DashboardAggregatorService {

    private final CustomerClient customerClient;
    private final ProductClient productClient;
    private final OrderClient orderClient;
    private final CartClient cartClient;
    private final AuthClient authClient;

    public DashboardAggregatorService(
            CustomerClient customerClient,
            ProductClient productClient,
            OrderClient orderClient,
            CartClient cartClient,
            AuthClient authClient) {

        this.customerClient = customerClient;
        this.productClient = productClient;
        this.orderClient = orderClient;
        this.cartClient = cartClient;
        this.authClient = authClient;
    }

   
    public DashboardStatsDTO getDashboardStats() {

        DashboardStatsDTO stats = new DashboardStatsDTO();

        stats.setCustomers(customerClient.getCustomerStats());
        stats.setProducts(productClient.getProductStats());
        stats.setProductTypes(productClient.getProductTypeStats());
        stats.setOrders(orderClient.getOrderStats());
        stats.setCarts(cartClient.getCartStats());
        stats.setUsers(authClient.getUserStats());

        return stats;
    }
    
   
}
