package com.storecontrol.backend.services.users;

import com.storecontrol.backend.config.language.MessageResolver;
import com.storecontrol.backend.infra.exceptions.InvalidDatabaseQueryException;
import com.storecontrol.backend.models.users.User;
import com.storecontrol.backend.models.users.Voluntary;
import com.storecontrol.backend.models.users.request.*;
import com.storecontrol.backend.repositories.users.VoluntaryRepository;
import com.storecontrol.backend.services.stands.AssociationService;
import com.storecontrol.backend.services.users.validation.VoluntaryValidation;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
// import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class VoluntaryService {

  private final VoluntaryValidation validation;
  private final VoluntaryRepository repository;
  private final UserService userService;
  private final AssociationService associationService;
  private final FunctionService functionService;

  @Transactional
  public Voluntary createVoluntary(String associationKey, UUID userId) {
    User user = userService.safeTakeUserByUuid(userId);

    return createVoluntary(associationKey, user);
  }

  @Transactional
  public Voluntary createVoluntary(String associationKey, User user) {
    validation.checkAssociationKey(associationKey);
    var associationUuid = associationService.safeTakeAssociationByKey(associationKey);
    var voluntary = new Voluntary(user, associationUuid);
    repository.save(voluntary);

    return voluntary;
  }

  public Voluntary takeVoluntaryByUuid(UUID uuid){
    // User manager = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    //  TODO: pegar voluntary do event
    // validation.checkVoluntaryPermission(uuid, user);
    return repository.findByUuidValidTrue(uuid)
        .orElseThrow(EntityNotFoundException::new);
  }

  public Voluntary takeVoluntaryByEventUuid(UUID eventUuid){
    User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    return repository.findByEventUuidValidTrue(user.getId(), eventUuid)
        .orElseThrow(EntityNotFoundException::new);
  }

  public Voluntary safeTakeVoluntaryByUuid(UUID uuid) {
    return repository.findByUuidValidTrue(uuid)
        .orElseThrow(() -> new InvalidDatabaseQueryException(
            MessageResolver.getInstance().getMessage("service.exception.voluntary.get.validation.error"),
            MessageResolver.getInstance().getMessage("service.exception.voluntary.get.validation.message"),
            uuid.toString())
        );
  }

  public Page<Voluntary> pageVolunteers(Pageable pageable) {
    return repository.findAllValidTrue(pageable);
  }

  public List<Voluntary> listVolunteers() {
    return repository.findAllValidTrue();
  }

  @Transactional
  public Voluntary updateFunctionFromVoluntary(UpdateVoluntaryFunctionRequest request) {
    // User manager = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    //  TODO: pegar voluntary do event
    // validation.checkManagerBelongsSelectedStand(request, manager);
    var voluntary = safeTakeVoluntaryByUuid(request.uuid());

    verifyUpdateFunction(request.functionUuid(), voluntary);

    return voluntary;
  }

  @Transactional
  public Voluntary updateVoluntaryRole(VoluntaryRoleRequest request) {
    var voluntary = safeTakeVoluntaryByUuid(request.uuid());
    validation.checkRootCantChangeRole(voluntary);

    voluntary.updateRole(request);

    return voluntary;
  }

  @Transactional
  public void deleteVoluntary(UUID uuid) {
    var voluntary = safeTakeVoluntaryByUuid(uuid);
    validation.checkRootCantBeDeleted(voluntary);

    voluntary.deleteVoluntary();
  }

  private void verifyUpdateFunction(UUID uuid, Voluntary voluntary) {
    if (uuid != null) {
      var function = functionService.takeFunctionByUuid(uuid);

      voluntary.updateFunction(function);
    } else {
      voluntary.updateFunction(null);
    }
  }
}
