package com.storecontrol.backend.models.enumerate;

public enum UserRole {
  ROLE_USER("user", false),
  ROLE_MANAGEMENT("management", false),
  ROLE_ADMIN("admin", true);

  private final String userRoleLower;
  private final boolean typeBoolean;

  UserRole(String userRoleLower, boolean typeBoolean) {
    this.userRoleLower = userRoleLower;
    this.typeBoolean = typeBoolean;
  }

  public static UserRole fromString(String type) {
    for(UserRole userRoleLower : UserRole.values()) {
      if (userRoleLower.userRoleLower.equalsIgnoreCase(type)){
        return userRoleLower;
      }
    }
    throw new IllegalArgumentException("No role type found from the passed String");
  }

  public String toString() {
    return this.userRoleLower;
  }

  public boolean isNotAdmin() {
    return !this.typeBoolean;
  }
}
