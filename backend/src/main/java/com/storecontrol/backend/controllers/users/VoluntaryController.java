package com.storecontrol.backend.controllers.users;

import com.storecontrol.backend.models.users.User;
import com.storecontrol.backend.models.users.Voluntary;
import com.storecontrol.backend.models.users.request.CreateVoluntaryRequest;
import com.storecontrol.backend.models.users.request.UpdateVoluntaryFunctionRequest;
import com.storecontrol.backend.models.users.request.VoluntaryRoleRequest;
import com.storecontrol.backend.models.users.response.ResponseSummaryVoluntary;
import com.storecontrol.backend.models.users.response.ResponseVoluntary;
import com.storecontrol.backend.services.users.VoluntaryService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("volunteers")
@RequiredArgsConstructor
public class VoluntaryController {

  private final VoluntaryService service;

  @PostMapping
  public ResponseEntity<ResponseVoluntary> createVoluntary(
    @PathVariable @Valid CreateVoluntaryRequest request
  ) {
    User securityUser = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    Voluntary voluntary = service.createVoluntary(request.associationKey(), securityUser);

    return ResponseEntity.ok(new ResponseVoluntary(voluntary));
  }

  @GetMapping("/{uuid}")
  public ResponseEntity<ResponseVoluntary> readVoluntary(
      @PathVariable @Valid UUID uuid
    ) {
    var response = new ResponseVoluntary(service.takeVoluntaryByUuid(uuid));

    return ResponseEntity.ok(response);
  }

  @GetMapping("event/{eventUuid}")
  public ResponseEntity<ResponseVoluntary> readVoluntaryByEventUuid(
      @PathVariable @Valid UUID eventUuid
    ) {
    var response = new ResponseVoluntary(service.takeVoluntaryByEventUuid(eventUuid));

    return ResponseEntity.ok(response);
  }

  @GetMapping
  public ResponseEntity<Page<ResponseSummaryVoluntary>> readVolunteers(
      Pageable pageable
  ) {
    var volunteers = service.pageVolunteers(pageable);

    var response = volunteers.map(ResponseSummaryVoluntary::new);
    return ResponseEntity.ok(response);
  }

  @GetMapping("/list")
  public ResponseEntity<List<ResponseSummaryVoluntary>> readListAssociations() {
    var volunteers = service.listVolunteers();

    var response = volunteers.stream().map(ResponseSummaryVoluntary::new).toList();
    return ResponseEntity.ok(response);
  }

  @PutMapping("/function")
  public ResponseEntity<ResponseVoluntary> updateFunctionFromVoluntary(
      @RequestBody @Valid UpdateVoluntaryFunctionRequest request
  ) {
    var response = new ResponseVoluntary(service.updateFunctionFromVoluntary(request));

    return ResponseEntity.ok(response);
  }

  @PutMapping("/role")
  public ResponseEntity<ResponseVoluntary> updateVoluntaryRole(
    @RequestBody @Valid VoluntaryRoleRequest request
  ) {
    var response = new ResponseVoluntary(service.updateVoluntaryRole(request));

    return ResponseEntity.ok(response);
  }

  @DeleteMapping("/{uuid}")
  public ResponseEntity<Void> deleteVoluntary(
    @PathVariable @Valid UUID uuid
  ) {
    service.deleteVoluntary(uuid);

    return ResponseEntity.noContent().build();
  }
}
