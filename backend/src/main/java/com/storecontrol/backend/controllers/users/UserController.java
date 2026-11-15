package com.storecontrol.backend.controllers.users;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.storecontrol.backend.models.users.User;
import com.storecontrol.backend.models.users.request.ForgotPasswordRequest;
import com.storecontrol.backend.models.users.request.UpdateUserRequest;
import com.storecontrol.backend.models.users.response.ResponseUser;
import com.storecontrol.backend.models.users.response.UserSummaryResponse;
import com.storecontrol.backend.services.users.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("users")
@RequiredArgsConstructor
public class UserController {

  private final UserService service;

  @GetMapping("/list")
  public ResponseEntity<List<UserSummaryResponse>> readListAssociations() {
    List<User> users = service.listUsers();

    var response = users.stream().map(UserSummaryResponse::new).toList();
    return ResponseEntity.ok(response);
  }
  
  @PutMapping
  public ResponseEntity<ResponseUser> updateUser(
      @RequestBody @Valid UpdateUserRequest request) {
    var response = new ResponseUser(service.updateUser(request));

    return ResponseEntity.ok(response);
  }

  @PutMapping("/forgot-password")
  public ResponseEntity<ResponseUser> forgotPassword(@RequestBody @Valid ForgotPasswordRequest request) {
    var response = new ResponseUser(service.forgotPassword(request));

    return ResponseEntity.ok(response);
  }
}
