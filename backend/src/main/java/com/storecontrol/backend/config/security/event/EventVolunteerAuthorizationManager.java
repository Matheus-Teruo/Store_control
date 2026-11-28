package com.storecontrol.backend.config.security.event;

import org.springframework.security.authorization.AuthorizationDecision;
import org.springframework.security.authorization.AuthorizationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.access.intercept.RequestAuthorizationContext;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

import java.util.Set;
import java.util.function.Supplier;

@Component
@RequiredArgsConstructor
public class EventVolunteerAuthorizationManager implements AuthorizationManager<RequestAuthorizationContext> {

    private static final Set<String> ALLOWED_EVENT_ROLES = Set.of("ROLE_VOLUNTARY", "ROLE_MANAGEMENT", "ROLE_ADMIN");

    private final EventAccessEvaluator accessEvaluator;

    @Override
    public AuthorizationDecision check(
        Supplier<Authentication> authentication,
        RequestAuthorizationContext context
    ) {
        boolean allowed = accessEvaluator.hasEventRole(
                (Authentication) authentication.get(),
                context.getRequest(),
                ALLOWED_EVENT_ROLES
        );
        return new AuthorizationDecision(allowed);
    }
}