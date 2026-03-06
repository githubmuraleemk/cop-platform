package cop.microservices.cop_api_gateway.security;

import java.util.List;
import java.util.Set;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

@Component
public class RoleBasedAuthorizationFilter {

    public GatewayFilter apply(List<String> allowedRoles) {

        return (exchange, chain) -> {

            String method = exchange.getRequest()
                    .getMethod()
                    .name();

            String rolesHeader = exchange.getRequest()
                    .getHeaders()
                    .getFirst("X-Roles");

            if (rolesHeader == null) {
                exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
                return exchange.getResponse().setComplete();
            }

            RolePermissionPolicy.Permission requiredPermission =
                    resolvePermission(method);

            boolean allowed = allowedRoles.stream().anyMatch(role ->
                    rolesHeader.contains(role) &&
                    RolePermissionPolicy.ROLE_PERMISSIONS
                        .getOrDefault(role, Set.of())
                        .contains(requiredPermission)
            );

            if (!allowed) {
                exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
                return exchange.getResponse().setComplete();
            }

            return chain.filter(exchange);
        };
    }

    private RolePermissionPolicy.Permission resolvePermission(String method) {
        return switch (method) {
            case "GET" -> RolePermissionPolicy.Permission.READ;
            case "POST" -> RolePermissionPolicy.Permission.CREATE;
            case "PUT", "PATCH" -> RolePermissionPolicy.Permission.UPDATE;
            case "DELETE" -> RolePermissionPolicy.Permission.DELETE;
            default -> throw new IllegalStateException("Unsupported HTTP method: " + method);
        };
    }
}
