package com.storecontrol.backend.models.events.request;

import java.time.LocalDateTime;
import java.util.UUID;

import com.storecontrol.backend.models.enumerate.EventStatus;
import com.storecontrol.backend.models.enumerate.EventTypeEnum;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UpdateEventRequest(
    @NotNull(message = "{request.validation.updateEvent.uuid.notNull}")
    UUID uuid,

    @Size(min = 3, message = "{request.validation.updateEvent.eventName.size}")
    @Pattern(regexp = "^[\\p{L}\\p{N}\\s]*$", message = "{request.validation.updateEvent.eventName.pattern}")
    String eventName,

    @Size(min = 3, message = "{request.validation.updateEvent.slug.size}")
    @Pattern(regexp = "^[\\p{L}\\p{N}-]*$", message = "{request.validation.updateEvent.slug.pattern}")
    String slug,

    @Pattern(regexp = "^[\\p{L}\\p{N}\\s/:;,.!()?\\\\-]*$", message = "{request.validation.updateEvent.description.pattern}")
    String description,

    EventTypeEnum eventType,
    
    @Size(min = 3, message = "{request.validation.createEvent.slug.size}")
    @Pattern(regexp = "^[\\p{L}\\p{N}\\s,-]*$", message = "{request.validation.createEvent.slug.pattern}")
    String location,

    EventStatus status,

    LocalDateTime startDate,

    LocalDateTime endDate
) {
}
