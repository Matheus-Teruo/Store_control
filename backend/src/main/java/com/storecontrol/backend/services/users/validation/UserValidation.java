package com.storecontrol.backend.services.users.validation;

import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;

import com.storecontrol.backend.config.language.MessageResolver;
import com.storecontrol.backend.infra.exceptions.InvalidDatabaseInsertionException;
import com.storecontrol.backend.infra.exceptions.InvalidDatabaseQueryException;
import com.storecontrol.backend.models.enumerate.UserRole;
import com.storecontrol.backend.models.users.User;
import com.storecontrol.backend.repositories.users.VoluntaryRepository;

import java.util.Map;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class UserValidation {

  private final VoluntaryRepository repository;

  public void checkUserPermission(UUID requestUuid, User user){
    if (!requestUuid.equals(user.getId())) {
      var role = user.getUserRole();
      if (role.equals(UserRole.ROLE_USER)) {
        throw new InvalidDatabaseQueryException(
            MessageResolver.getInstance().getMessage("validation.voluntary.checkAuthentication.voluntaryMatch.error"),
            MessageResolver.getInstance().getMessage("validation.voluntary.checkAuthentication.voluntaryMatch.message"),
            requestUuid.toString()
        );
      }
    }
  }

  public void checkUserAuthentication(UUID requestUuid, User user){
    if (!requestUuid.equals(user.getId())) {
      var role = user.getUserRole();
      if (!role.equals(UserRole.ROLE_USER)) {
        throw new InvalidDatabaseQueryException(
            MessageResolver.getInstance().getMessage("validation.voluntary.checkAuthentication.voluntaryMatch.error"),
            MessageResolver.getInstance().getMessage("validation.voluntary.checkAuthentication.voluntaryMatch.message"),
            requestUuid.toString()
        );
      }
    }
  }

  public void checkNameDuplication(String username, String fullname) {
    if (username != null && repository.existsByUserUsername(username)) {
      throw new InvalidDatabaseInsertionException(
          MessageResolver.getInstance().getMessage("validation.voluntary.checkUsername.nameDuplication.error"),
          MessageResolver.getInstance().getMessage("validation.voluntary.checkUsername.nameDuplication.message"),
          Map.of(
              MessageResolver.getInstance().getMessage("validation.voluntary.checkUsername.nameDuplication.field"),
              username
          )
      );
    }
    if (fullname != null && repository.existsByFullname(fullname)) {
      throw new InvalidDatabaseInsertionException(
          MessageResolver.getInstance().getMessage("validation.voluntary.checkFullname.nameDuplication.error"),
          MessageResolver.getInstance().getMessage("validation.voluntary.checkFullname.nameDuplication.message"),
          Map.of(
              MessageResolver.getInstance().getMessage("validation.voluntary.checkFullname.nameDuplication.field"),
              fullname
          )
      );
    }
  }

  public void checkRootFullname(UUID uuid, String fullname) {
    if (fullname != null && repository.existsByUuidAndFullname(uuid, "Root User")) {
      throw new InvalidDatabaseInsertionException(
          MessageResolver.getInstance().getMessage("validation.voluntary.checkFullname.RootCantChange.error"),
          MessageResolver.getInstance().getMessage("validation.voluntary.checkFullname.RootCantChange.message"),
          Map.of(
              MessageResolver.getInstance().getMessage("validation.voluntary.checkFullname.RootCantChange.field"),
              fullname
          )
      );
    }
  }

  public void checkRootCantChangeRole(User user) {
    if (user.getFullname().equals("Root User")) {
      throw new InvalidDatabaseInsertionException(
          MessageResolver.getInstance().getMessage("validation.voluntary.checkRootRole.invalidChangeRole.error"),
          MessageResolver.getInstance().getMessage("validation.voluntary.checkRootRole.invalidChangeRole.message"),
          Map.of(
              MessageResolver.getInstance().getMessage("validation.voluntary.checkRootRole.invalidChangeRole.field"),
              user.getFullname()
          )
      );
    }
  }

  public void checkOnlyRootCanChangePassword(User admin) {
    if (!admin.getFullname().equals("Root User")) {
      throw new InvalidDatabaseInsertionException(
          MessageResolver.getInstance().getMessage("validation.voluntary.checkAdmin.invalidChangePassword.error"),
          MessageResolver.getInstance().getMessage("validation.voluntary.checkAdmin.invalidChangePassword.message"),
          Map.of(
              MessageResolver.getInstance().getMessage("validation.voluntary.checkAdmin.invalidChangePassword.field"),
              admin.getFullname()
          )
      );
    }
  }

  public void checkRootCantBeDeleted(User user) {
    if (user.getFullname().equals("Root User")) {
      throw new InvalidDatabaseInsertionException(
          MessageResolver.getInstance().getMessage("validation.voluntary.checkRoot.invalidDelete.error"),
          MessageResolver.getInstance().getMessage("validation.voluntary.checkRoot.invalidDelete.message"),
          Map.of(
              MessageResolver.getInstance().getMessage("validation.voluntary.checkRoot.invalidDelete.field"),
              user.getFullname()
          )
      );
    }
  }
}
