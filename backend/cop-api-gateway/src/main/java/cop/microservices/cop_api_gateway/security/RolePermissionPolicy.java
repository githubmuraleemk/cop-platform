package cop.microservices.cop_api_gateway.security;

import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

public final class RolePermissionPolicy {

    public enum Permission {
        READ, CREATE, UPDATE, DELETE
    }

    public static final Map<String, Set<Permission>> ROLE_PERMISSIONS = Map.of(
        "ROLE_CUSTOMER", EnumSet.of(Permission.READ, Permission.CREATE, Permission.UPDATE, Permission.DELETE),
        "ROLE_PRODUCT_ADMIN",  EnumSet.of(Permission.READ, Permission.CREATE, Permission.UPDATE),
        "ROLE_ORDER_ADMIN",    EnumSet.of(Permission.READ, Permission.CREATE, Permission.UPDATE, Permission.DELETE),
        "ROLE_CART_ADMIN",     EnumSet.of(Permission.READ, Permission.CREATE, Permission.UPDATE, Permission.DELETE),

        "ROLE_SUPPORT",        EnumSet.of(Permission.READ, Permission.UPDATE),

        "ROLE_SUPER_ADMIN",    EnumSet.allOf(Permission.class)
    );

    private RolePermissionPolicy() {}
}

