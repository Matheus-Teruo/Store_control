package com.storecontrol.backend.config.security.event;

import java.io.IOException;
import java.util.UUID;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.storecontrol.backend.models.users.User;
import com.storecontrol.backend.repositories.events.EventRepository;
import com.storecontrol.backend.repositories.users.VoluntaryRepository;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class EventContextFilter extends OncePerRequestFilter {

    public static final String EVENT_HEADER = "X-Event-Id";

    private final EventRepository eventRepository;
    private final VoluntaryRepository voluntaryRepository;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {
        try {
            String rawEventId = request.getHeader(EVENT_HEADER);
            if (rawEventId != null && !rawEventId.isBlank()) {
                UUID eventUuid = UUID.fromString(rawEventId.trim());
                eventRepository.findById(eventUuid).ifPresent(event -> {
                    EventContext.setCurrentEvent(event);
                    resolveVolunteer(event.getUuid());
                });
            }

            filterChain.doFilter(request, response);
        } finally {
            EventContext.clear();
        }
    }

    private void resolveVolunteer(UUID eventUuid) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || auth instanceof AnonymousAuthenticationToken) {
            return;
        }

        User user = (User) auth.getPrincipal();
        voluntaryRepository.findByUserIdAndEventIdValidTrue(user.getId(), eventUuid)
                .ifPresent(EventContext::setCurrentVolunteer);
    }
}
