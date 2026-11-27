package com.storecontrol.backend.config.security.permission;

import org.springframework.http.HttpMethod;

import java.util.List;

public final class SecurityRules {

    private SecurityRules() {}

    public static final List<EndpointRule> RULES = List.of(
        // --- PUBLIC ---
        new EndpointRule(HttpMethod.GET, "/products", AccessScope.PUBLIC),
        new EndpointRule(HttpMethod.GET, "/products/list/{standUuid}", AccessScope.PUBLIC),
        new EndpointRule(HttpMethod.GET, "/products/{uuid}", AccessScope.PUBLIC),
        new EndpointRule(HttpMethod.GET, "/stands/list", AccessScope.PUBLIC),
        new EndpointRule(HttpMethod.GET, "/tags/list", AccessScope.PUBLIC),
        new EndpointRule(HttpMethod.GET, "/customers/card/{cardId}", AccessScope.PUBLIC),
        new EndpointRule(HttpMethod.POST, "/auth/login", AccessScope.PUBLIC),
        new EndpointRule(HttpMethod.POST, "/auth/signup", AccessScope.PUBLIC),

        // --- AUTHENTICATED ---
        new EndpointRule(HttpMethod.GET, "/auth/check", AccessScope.AUTHENTICATED),
        new EndpointRule(HttpMethod.GET, "/purchases/last3", AccessScope.AUTHENTICATED),
        new EndpointRule(HttpMethod.GET, "/purchases/{uuid}", AccessScope.AUTHENTICATED),
        new EndpointRule(HttpMethod.GET, "/recharges/last3", AccessScope.AUTHENTICATED),
        new EndpointRule(HttpMethod.GET, "/recharges/{uuid}", AccessScope.AUTHENTICATED),
        new EndpointRule(HttpMethod.GET, "/trades/{uuid}", AccessScope.AUTHENTICATED),
        new EndpointRule(HttpMethod.GET, "/volunteers/{uuid}", AccessScope.AUTHENTICATED),

        new EndpointRule(HttpMethod.POST, "/auth/logout", AccessScope.AUTHENTICATED),
        new EndpointRule(HttpMethod.POST, "/customers/finalize", AccessScope.AUTHENTICATED),
        new EndpointRule(HttpMethod.POST, "/purchases", AccessScope.AUTHENTICATED),
        new EndpointRule(HttpMethod.POST, "/recharges", AccessScope.AUTHENTICATED),
        new EndpointRule(HttpMethod.POST, "/trades", AccessScope.AUTHENTICATED),

        new EndpointRule(HttpMethod.PUT, "/purchases", AccessScope.AUTHENTICATED),
        new EndpointRule(HttpMethod.PUT, "/volunteers", AccessScope.AUTHENTICATED),
        new EndpointRule(HttpMethod.PUT, "/users", AccessScope.AUTHENTICATED),

        new EndpointRule(HttpMethod.DELETE, "/customers/finalize", AccessScope.AUTHENTICATED),
        new EndpointRule(HttpMethod.DELETE, "/purchases", AccessScope.AUTHENTICATED),
        new EndpointRule(HttpMethod.DELETE, "/recharges", AccessScope.AUTHENTICATED),
        new EndpointRule(HttpMethod.DELETE, "/trades/{cardId}/{uuid}", AccessScope.AUTHENTICATED),

        // --- GLOBAL_MANAGEMENT ---
        new EndpointRule(HttpMethod.GET, "/users/list", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/volunteers", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/volunteers/list", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/associations/list", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/functions", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/purchases", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/trades", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/stands/list-all", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/registers/{uuid}", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/registers", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/registers/list", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/registers/list-all", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/transactions/last3", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/transactions/{uuid}", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/statistics/registers/payment-type", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/statistics/registers/recharges", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/statistics/stands", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/statistics/stands/products", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/statistics/stands/purchases", AccessScope.GLOBAL_MANAGEMENT),

        new EndpointRule(HttpMethod.POST, "/products", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.POST, "/products/upload-image/{uuid}", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.POST, "/transactions", AccessScope.GLOBAL_MANAGEMENT),

        new EndpointRule(HttpMethod.PUT, "/volunteers/function", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.PUT, "/products", AccessScope.GLOBAL_MANAGEMENT),

        new EndpointRule(HttpMethod.DELETE, "/products", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.DELETE, "/transactions", AccessScope.GLOBAL_MANAGEMENT)
    );
}