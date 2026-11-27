package com.storecontrol.backend.models.events.request;

import java.time.LocalDateTime;
import com.storecontrol.backend.models.enumerate.EventTypeEnum;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateEventRequest(
    @NotBlank (message = "{request.validation.createEvent.eventName.notBlank}")
    @Size(min = 3, message = "{request.validation.createEvent.eventName.size}")
    @Pattern(regexp = "^[\\p{L}\\p{N}\\s]*$", message = "{request.validation.createEvent.eventName.pattern}")
    String eventName,

    @NotBlank (message = "{request.validation.createEvent.slug.notBlank}")
    @Size(min = 3, message = "{request.validation.createEvent.slug.size}")
    @Pattern(regexp = "^[\\p{L}\\p{N}-]*$", message = "{request.validation.createEvent.slug.pattern}")
    String slug,

    @Pattern(regexp = "^[\\p{L}\\p{N}\\s/:;,.!()?\\\\-]*$", message = "{request.validation.createEvent.description.pattern}")
    String description,

    @NotNull
    EventTypeEnum eventType,

    @Size(min = 3, message = "{request.validation.createEvent.slug.size}")
    @Pattern(regexp = "^[\\p{L}\\p{N}\\s,-]*$", message = "{request.validation.createEvent.slug.pattern}")
    String location,

    LocalDateTime startDate,

    LocalDateTime endDate
) {
}
