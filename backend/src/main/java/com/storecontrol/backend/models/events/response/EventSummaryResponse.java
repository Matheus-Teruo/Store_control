package com.storecontrol.backend.models.events.response;

import java.time.LocalDateTime;
import java.util.UUID;

import com.storecontrol.backend.models.enumerate.EventStatus;
import com.storecontrol.backend.models.events.Event;

public record EventSummaryResponse(
    UUID uuid,
    String eventName,
    String slug,
    LocalDateTime startDate,
    LocalDateTime endDate,
    EventStatus status
) {
    public EventSummaryResponse(Event event){
        this(
            event.getUuid(),
            event.getEventName(),
            event.getSlug(),
            event.getStartDate(),
            event.getEndDate(),
            event.getStatus()
        );
    }
}
