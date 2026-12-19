package com.storecontrol.backend.models.users.response;

import java.util.UUID;

import com.storecontrol.backend.models.users.User;

public record ResponseUserDetails(
    UUID uuid,
    String username,
    String fullname,
    String userRole
) {

  public ResponseUserDetails(User user) {
    this(user.getId(),
        user.getUsername(),
        user.getFullname(),
        user.getUserRole().toString());
  }
}
