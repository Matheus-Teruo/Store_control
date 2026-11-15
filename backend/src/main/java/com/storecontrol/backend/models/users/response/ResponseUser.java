package com.storecontrol.backend.models.users.response;

import java.util.UUID;

import com.storecontrol.backend.models.users.User;

public record ResponseUser(
    UUID uuid,
    String Fullname,
    String voluntaryRole
) {

  public ResponseUser(User user) {
    this(user.getId(),
        user.getFullname().split(" ")[0],
        user.getUserRole().toString());
  }
}
