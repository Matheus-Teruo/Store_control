package com.storecontrol.backend.models.users.request;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record UpdateVoluntaryFunctionRequest(
    @NotNull(message = "{request.validation.updateVoluntaryFunction.uuid.notNull}")
    UUID uuid,

    UUID functionUuid
) {
}
