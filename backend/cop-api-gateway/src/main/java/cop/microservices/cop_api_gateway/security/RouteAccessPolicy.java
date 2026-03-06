package cop.microservices.cop_api_gateway.security;

import java.util.List;

public final class RouteAccessPolicy {

    private RouteAccessPolicy() {}

    public static final List<String> CUSTOMER_ACCESS = List.of(
        "ROLE_CUSTOMER",
        "ROLE_SUPPORT",
        "ROLE_SUPER_ADMIN"
    );

    public static final List<String> PRODUCT_ACCESS = List.of(
        "ROLE_PRODUCT_ADMIN",
        "ROLE_SUPPORT",
        "ROLE_SUPER_ADMIN"
    );

    public static final List<String> ORDER_ACCESS = List.of(
        "ROLE_ORDER_ADMIN",
        "ROLE_SUPPORT",
        "ROLE_SUPER_ADMIN",
        "ROLE_CUSTOMER"
    );

    public static final List<String> CART_ACCESS = List.of(
        "ROLE_CART_ADMIN",
        "ROLE_SUPPORT",
        "ROLE_SUPER_ADMIN",
        "ROLE_CUSTOMER"
    );
    
    public static final List<String> ADMIN_ACCESS = List.of(            
            "ROLE_SUPER_ADMIN"
        );
}


