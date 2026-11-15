package com.storecontrol.backend.models.users.request;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record ForgotPasswordRequest(
    @NotNull(message = "{request.validation.updateVoluntaryPassword.uuid.notNull}")
    UUID uuid
) {
}
