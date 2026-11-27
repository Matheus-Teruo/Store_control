package com.storecontrol.backend.config.security.Event;

import java.util.Set;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import com.storecontrol.backend.models.events.Event;
import com.storecontrol.backend.models.users.Voluntary;

import jakarta.servlet.http.HttpServletRequest;

@Component
public class EventAccessEvaluator {

    public static final String DENY_REASON_ATTR = "ACCESS_DENY_REASON";

    public boolean hasEventRole(
            Authentication authentication,
            HttpServletRequest request,
            Set<String> allowedEventRoles
    ) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return false;
        }

        // boolean isGlobalAdmin = authentication.getAuthorities().stream()
        //         .anyMatch(auth -> "ROLE_ADMIN".equals(auth.getAuthority()));
        // if (isGlobalAdmin) {
        //     return true;
        // }

        Event currentEvent = EventContext.getCurrentEventOrNull();
        if (currentEvent == null || !Boolean.TRUE.equals(currentEvent.getValid()) ) {
            request.setAttribute(DENY_REASON_ATTR, "EVENT_CONTEXT_MISSING");
            return false;
        }

        Voluntary volunteer = EventContext.getCurrentVolunteerOrNull();
        if (volunteer == null || !Boolean.TRUE.equals(volunteer.getValid()) ) {
            request.setAttribute(DENY_REASON_ATTR, "NOT_EVENT_VOLUNTEER");
            return false;
        }

        String roleName = volunteer.getVoluntaryRole().name();
        if (!allowedEventRoles.contains(roleName)) {
            request.setAttribute(DENY_REASON_ATTR, "INSUFFICIENT_EVENT_ROLE");
            return false;
        }

        return true;
    }
}