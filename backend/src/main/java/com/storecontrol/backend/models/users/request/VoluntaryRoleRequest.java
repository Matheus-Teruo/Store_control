package com.storecontrol.backend.models.users.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record VoluntaryRoleRequest(
    @NotNull(message = "{request.validation.roleVoluntary.uuid.notNull}")
    UUID uuid,

    @NotBlank(message = "{request.validation.roleVoluntary.voluntaryRole.notBlank}")
    String voluntaryRole
) {
}
