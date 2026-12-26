package com.storecontrol.backend.models.events.response;

import java.util.UUID;

import com.storecontrol.backend.models.events.Event;

public record EventSummaryAdminResponse(
    UUID uuid,
    String eventName,
    String slug,
    String bannerImg,
    String eventType,
    String location,
    String status
) {
    public EventSummaryAdminResponse(Event event){
        this(
            event.getUuid(),
            event.getEventName(),
            event.getSlug(),
            event.getBannerImg(),
            event.getEventType().toLowerCase(),
            event.getLocation(),
            event.getStatus().toLowerCase()
        );
    }
}
