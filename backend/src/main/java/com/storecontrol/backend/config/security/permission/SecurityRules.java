package com.storecontrol.backend.config.security.permission;

import org.springframework.http.HttpMethod;

import java.util.List;

public final class SecurityRules {

    private SecurityRules() {}

    public static final List<EndpointRule> RULES = List.of(
        // --- PUBLIC ---
        new EndpointRule(HttpMethod.GET, "/events/{uuid}", AccessScope.PUBLIC),
        new EndpointRule(HttpMethod.GET, "/events", AccessScope.PUBLIC),
        new EndpointRule(HttpMethod.GET, "/events/list", AccessScope.PUBLIC),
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
        new EndpointRule(HttpMethod.GET, "/users/{uuid}", AccessScope.AUTHENTICATED),
        new EndpointRule(HttpMethod.GET, "/volunteers/{uuid}", AccessScope.AUTHENTICATED),

        new EndpointRule(HttpMethod.POST, "/auth/logout", AccessScope.AUTHENTICATED),

        new EndpointRule(HttpMethod.PUT, "/users", AccessScope.AUTHENTICATED),

        // --- EVENT_VOLUNTEER ---
        new EndpointRule(HttpMethod.GET, "/purchases/last3", AccessScope.EVENT_VOLUNTEER),
        new EndpointRule(HttpMethod.GET, "/purchases/{uuid}", AccessScope.EVENT_VOLUNTEER),
        new EndpointRule(HttpMethod.GET, "/recharges/last3", AccessScope.EVENT_VOLUNTEER),
        new EndpointRule(HttpMethod.GET, "/recharges/{uuid}", AccessScope.EVENT_VOLUNTEER),
        new EndpointRule(HttpMethod.GET, "/trades/{uuid}", AccessScope.EVENT_VOLUNTEER),

        new EndpointRule(HttpMethod.POST, "/customers/finalize", AccessScope.EVENT_VOLUNTEER),
        new EndpointRule(HttpMethod.POST, "/purchases", AccessScope.EVENT_VOLUNTEER),
        new EndpointRule(HttpMethod.POST, "/recharges", AccessScope.EVENT_VOLUNTEER),
        new EndpointRule(HttpMethod.POST, "/trades", AccessScope.EVENT_VOLUNTEER),

        new EndpointRule(HttpMethod.PUT, "/purchases", AccessScope.EVENT_VOLUNTEER),
        new EndpointRule(HttpMethod.PUT, "/volunteers", AccessScope.EVENT_VOLUNTEER),

        new EndpointRule(HttpMethod.DELETE, "/customers/finalize", AccessScope.EVENT_VOLUNTEER),
        new EndpointRule(HttpMethod.DELETE, "/purchases", AccessScope.EVENT_VOLUNTEER),
        new EndpointRule(HttpMethod.DELETE, "/recharges", AccessScope.EVENT_VOLUNTEER),
        new EndpointRule(HttpMethod.DELETE, "/trades/{cardId}/{uuid}", AccessScope.EVENT_VOLUNTEER),

        // --- EVENT_MANAGEMENT ---
        new EndpointRule(HttpMethod.GET, "/volunteers", AccessScope.EVENT_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/volunteers/list", AccessScope.EVENT_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/functions", AccessScope.EVENT_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/purchases", AccessScope.EVENT_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/trades", AccessScope.EVENT_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/stands/list-all", AccessScope.EVENT_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/registers/{uuid}", AccessScope.EVENT_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/registers", AccessScope.EVENT_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/registers/list", AccessScope.EVENT_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/registers/list-all", AccessScope.EVENT_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/transactions/last3", AccessScope.EVENT_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/transactions/{uuid}", AccessScope.EVENT_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/statistics/registers/payment-type", AccessScope.EVENT_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/statistics/registers/recharges", AccessScope.EVENT_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/statistics/stands", AccessScope.EVENT_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/statistics/stands/products", AccessScope.EVENT_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/statistics/stands/purchases", AccessScope.EVENT_MANAGEMENT),

        new EndpointRule(HttpMethod.POST, "/products", AccessScope.EVENT_MANAGEMENT),
        new EndpointRule(HttpMethod.POST, "/products/upload-image/{uuid}", AccessScope.EVENT_MANAGEMENT),
        new EndpointRule(HttpMethod.POST, "/transactions", AccessScope.EVENT_MANAGEMENT),

        new EndpointRule(HttpMethod.PUT, "/volunteers/function", AccessScope.EVENT_MANAGEMENT),
        new EndpointRule(HttpMethod.PUT, "/products", AccessScope.EVENT_MANAGEMENT),

        new EndpointRule(HttpMethod.DELETE, "/products", AccessScope.EVENT_MANAGEMENT),
        new EndpointRule(HttpMethod.DELETE, "/transactions", AccessScope.EVENT_MANAGEMENT),

        // --- GLOBAL_MANAGEMENT ---
        new EndpointRule(HttpMethod.GET, "/associations/{uuid}", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/associations", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/associations/list", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/users/list", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/stands/{uuid}", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/stands", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.GET, "/tags", AccessScope.GLOBAL_MANAGEMENT),

        new EndpointRule(HttpMethod.POST, "/associations", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.POST, "/stands", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.POST, "/tags", AccessScope.GLOBAL_MANAGEMENT),

        new EndpointRule(HttpMethod.PUT, "/associations", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.PUT, "/stands", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.PUT, "/tags", AccessScope.GLOBAL_MANAGEMENT),

        new EndpointRule(HttpMethod.DELETE, "/associations/{uuid}", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.DELETE, "/stands/{uuid}", AccessScope.GLOBAL_MANAGEMENT),
        new EndpointRule(HttpMethod.DELETE, "/tags/{uuid}", AccessScope.GLOBAL_MANAGEMENT),

        // --- GLOBAL_ADMIN ---
        new EndpointRule(HttpMethod.POST, "/events", AccessScope.GLOBAL_ADMIN),
        new EndpointRule(HttpMethod.POST, "/events/upload-image/{uuid}", AccessScope.GLOBAL_ADMIN),

        new EndpointRule(HttpMethod.PUT, "/events", AccessScope.GLOBAL_ADMIN),

        new EndpointRule(HttpMethod.DELETE, "/events/{uuid}", AccessScope.GLOBAL_ADMIN)
    );
}