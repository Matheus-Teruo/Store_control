package com.storecontrol.backend.models.events.response;

import java.time.LocalDateTime;
import java.util.UUID;

import com.storecontrol.backend.models.events.Event;

public record EventResponse(
    UUID uuid,
    String eventName,
    String slug,
    String bannerImg,
    String description,
    String eventType,
    String location,
    LocalDateTime startDate,
    LocalDateTime endDate,
    String status
) {
    public EventResponse(Event event){
        this(
            event.getUuid(),
            event.getEventName(),
            event.getSlug(),
            event.getBannerImg(),
            event.getDescription(),
            event.getEventType().toLowerCase(),
            event.getLocation(),
            event.getStartDate(),
            event.getEndDate(),
            event.getStatus().toLowerCase()
        );
    }
}
