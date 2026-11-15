package com.storecontrol.backend.controllers.users;

import com.storecontrol.backend.config.security.TokenServiceConfig;
import com.storecontrol.backend.models.users.User;
import com.storecontrol.backend.models.users.request.ForgotPasswordRequest;
import com.storecontrol.backend.models.users.request.LoginUserRequest;
import com.storecontrol.backend.models.users.request.SignupUserRequest;
import com.storecontrol.backend.models.users.request.UpdateUserRequest;
import com.storecontrol.backend.models.users.response.ResponseUser;
import com.storecontrol.backend.services.users.UserService;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("auth")
@RequiredArgsConstructor
public class AuthController {

  private final AuthenticationManager manager;
  private final TokenServiceConfig tokenService;
  private final UserService service;

  @PostMapping("/signup")
  public ResponseEntity<ResponseUser> signup(
      @RequestBody @Valid
      SignupUserRequest request,
      HttpServletResponse response) {
    var user = service.createUser(request);

    var authenticationToken = new UsernamePasswordAuthenticationToken(request.username(), request.password());
    var authentication = manager.authenticate(authenticationToken);

    var tokenJWT = tokenService.generateToken((User) authentication.getPrincipal());

    response.addCookie(createCookie(tokenJWT, 24));

    URI location = ServletUriComponentsBuilder
        .fromCurrentRequest()
        .path("/{uuid}")
        .buildAndExpand(user.getId())
        .toUri();

    return ResponseEntity.created(location).body(new ResponseUser(user));
  }

  @PostMapping("/login")
  public ResponseEntity<ResponseUser> login(
      @RequestBody @Valid
      LoginUserRequest request,
      HttpServletResponse response) {
    var authenticationToken = new UsernamePasswordAuthenticationToken(request.username(), request.password());
    var authentication = manager.authenticate(authenticationToken);

    var tokenJWT = tokenService.generateToken((User) authentication.getPrincipal());

    response.addCookie(createCookie(tokenJWT, 24));

    return ResponseEntity.ok(new ResponseUser((User) authentication.getPrincipal()));
  }

  @GetMapping("/check")
  public ResponseEntity<ResponseUser> user(HttpServletRequest request) {
    User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

    return ResponseEntity.ok(new ResponseUser(user));
  }

  @PostMapping("/logout")
  public ResponseEntity<Void> logout(HttpServletResponse response) {
    response.addCookie(createCookie("", 0));

    return ResponseEntity.noContent().build();
  }

  private Cookie createCookie(String tokenJWT, int hours) {
    Cookie authCookie = new Cookie("auth", tokenJWT);
    authCookie.setHttpOnly(true);
    authCookie.setSecure(true);
    authCookie.setPath("/");
    authCookie.setMaxAge(60 * 60 * hours);
    authCookie.setAttribute("SameSite", "None");
    return authCookie;
  }
}
