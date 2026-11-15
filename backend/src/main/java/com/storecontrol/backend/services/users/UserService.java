package com.storecontrol.backend.services.users;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import com.storecontrol.backend.config.language.MessageResolver;
import com.storecontrol.backend.infra.exceptions.InvalidDatabaseQueryException;
import com.storecontrol.backend.models.users.User;
import com.storecontrol.backend.models.users.request.ForgotPasswordRequest;
import com.storecontrol.backend.models.users.request.SignupUserRequest;
import com.storecontrol.backend.models.users.request.UpdateUserRequest;
import com.storecontrol.backend.repositories.users.UserRepository;
import com.storecontrol.backend.services.users.validation.UserValidation;
import com.storecontrol.backend.utils.RandomString;

import java.util.List;
import java.util.UUID;

@Service 
@RequiredArgsConstructor 
public class UserService {

  private static final String NEW_PASSWORD = "ChangeMe";

  private final UserValidation validation;
  private final UserRepository repository;
  private final PasswordEncoder passwordEncoder;

  @Transactional
  public User createUser(SignupUserRequest request) {
    validation.checkNameDuplication(request.username(), request.fullname());
    var user = new User(request, passwordEncoder.encode(request.password()));
    repository.save(user);

    return user;
  }

  public User takeVoluntaryByUuid(UUID uuid){
    User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    validation.checkUserPermission(uuid, user);
    return repository.findByUuidValidTrue(uuid)
        .orElseThrow(EntityNotFoundException::new);
  }

  public User safeTakeUserByUuid(UUID uuid) {
    return repository.findByUuidValidTrue(uuid)
        .orElseThrow(() -> new InvalidDatabaseQueryException(
            MessageResolver.getInstance().getMessage("service.exception.voluntary.get.validation.error"),
            MessageResolver.getInstance().getMessage("service.exception.voluntary.get.validation.message"),
            uuid.toString())
        );
  }

  public List<User> listUsers() {
    return repository.findAllValidTrue();
  }

  @Transactional
  public User updateUser(UpdateUserRequest request) {
    User user = safeTakeUserByUuid(request.uuid());
    validation.checkUserAuthentication(request.uuid(), user);
    validation.checkNameDuplication(request.username(), request.fullname());
    validation.checkRootFullname(request.uuid(), request.fullname());

    String newPassword = "";
    boolean newPasswordFlag = false;
    if (request.password() != null) {
      newPassword = request.password();
      newPasswordFlag = true;
    }
    user.update(request,  passwordEncoder.encode(newPassword), newPasswordFlag);

    return user;
  }


  @Transactional
  public User forgotPassword(ForgotPasswordRequest request) {
    User admin = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    validation.checkOnlyRootCanChangePassword(admin);
    User user = safeTakeUserByUuid(request.uuid());

    String newPassword = NEW_PASSWORD + RandomString.length3();

    user.updatePassword(passwordEncoder.encode(newPassword));

    return user;
  }

  @Transactional
  public void deleteUser(UUID uuid) {
    User user = safeTakeUserByUuid(uuid);
    validation.checkRootCantBeDeleted(user);

    user.delete();
  }

}
