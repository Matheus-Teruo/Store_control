package com.storecontrol.backend.models.users.response;

import java.util.UUID;

import com.storecontrol.backend.models.users.User;

public record UserSummaryResponse(
    UUID uuid,
    String firstName,
    String voluntaryRole
) {

    public UserSummaryResponse(User user) {
    this(user.getId(),
        user.getFullname().split(" ")[0],
        user.getUserRole().toString());
    }
}
