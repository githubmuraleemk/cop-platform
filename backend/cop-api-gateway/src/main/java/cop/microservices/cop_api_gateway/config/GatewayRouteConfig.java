package cop.microservices.cop_api_gateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import cop.microservices.cop_api_gateway.security.JwtAuthenticationFilter;
import cop.microservices.cop_api_gateway.security.RoleBasedAuthorizationFilter;
import cop.microservices.cop_api_gateway.security.RouteAccessPolicy;

@Configuration
public class GatewayRouteConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final RoleBasedAuthorizationFilter roleFilter;

    public GatewayRouteConfig(
            JwtAuthenticationFilter jwtAuthenticationFilter,
            RoleBasedAuthorizationFilter roleFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
        this.roleFilter = roleFilter;
    }

    @Bean
    public RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {

        return builder.routes()

            .route("product-service", r -> r
                .path("/api/products/**")
                .filters(f -> f
                    .filter(jwtAuthenticationFilter)
                    .filter(roleFilter.apply(RouteAccessPolicy.PRODUCT_ACCESS))
                )
                .uri("lb://PRODUCT-SERVICE")
            )

            .route("order-service", r -> r
                .path("/api/orders/**")
                .filters(f -> f
                    .filter(jwtAuthenticationFilter)
                    .filter(roleFilter.apply(RouteAccessPolicy.ORDER_ACCESS))
                )
                .uri("lb://ORDER-SERVICE")
            )

            .route("cart-service", r -> r
                .path("/api/cart/**")
                .filters(f -> f
                    .filter(jwtAuthenticationFilter)
                    .filter(roleFilter.apply(RouteAccessPolicy.CART_ACCESS))
                )
                .uri("lb://CART-SERVICE")
            )

            .route("customer-service", r -> r
                .path("/api/customers/**")
                .filters(f -> f
                    .filter(jwtAuthenticationFilter)
                    .filter(roleFilter.apply(RouteAccessPolicy.CUSTOMER_ACCESS))
                )
                .uri("lb://CUSTOMER-SERVICE")
            )
            
            .route("admin-dashboard-service", r -> r
            	    .path("/api/admin/dashboard/**")
            	    .filters(f -> f
            	        .filter(jwtAuthenticationFilter)
            	        .filter(roleFilter.apply(RouteAccessPolicy.ADMIN_ACCESS))
            	    )
            	    .uri("lb://ADMIN-DASHBOARD-SERVICE")
            	)

            .build();
    }
}

