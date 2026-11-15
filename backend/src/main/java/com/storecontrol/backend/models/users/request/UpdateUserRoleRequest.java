package com.storecontrol.backend.models.users.request;

import com.storecontrol.backend.models.enumerate.UserRole;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record UpdateUserRoleRequest(
    @NotNull(message = "{request.validation.updateUserRole.uuid.notNull}")
    UUID uuid,

    @NotNull(message = "{request.validation.updateUserRole.userRole.notNull}")
    UserRole userRole
) {
}
