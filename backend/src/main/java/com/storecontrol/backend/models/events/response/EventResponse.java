package com.storecontrol.backend.models.events.response;

import java.time.LocalDateTime;
import java.util.UUID;

import com.storecontrol.backend.models.enumerate.EventStatus;
import com.storecontrol.backend.models.enumerate.EventTypeEnum;
import com.storecontrol.backend.models.events.Event;

public record EventResponse(
    UUID uuid,
    String eventName,
    String slug,
    String description,
    EventTypeEnum eventType,
    LocalDateTime startDate,
    LocalDateTime endDate,
    EventStatus status
) {
    public EventResponse(Event event){
        this(
            event.getUuid(),
            event.getEventName(),
            event.getSlug(),
            event.getDescription(),
            event.getEventType(),
            event.getStartDate(),
            event.getEndDate(),
            event.getStatus()
        );
    }
}
