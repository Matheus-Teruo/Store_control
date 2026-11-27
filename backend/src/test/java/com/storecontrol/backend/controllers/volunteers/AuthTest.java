package com.storecontrol.backend.controllers.volunteers;

import com.storecontrol.backend.BaseTest;
import com.storecontrol.backend.config.security.service.TokenServiceConfig;
import com.storecontrol.backend.models.users.User;
import com.storecontrol.backend.models.users.request.LoginUserRequest;
import com.storecontrol.backend.models.users.request.SignupUserRequest;
import com.storecontrol.backend.models.users.response.ResponseUser;
import com.storecontrol.backend.services.users.UserService;
import com.storecontrol.backend.services.users.VoluntaryService;

import jakarta.servlet.http.Cookie;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.UUID;

import static com.storecontrol.backend.TestDataFactory.*;
import static org.hamcrest.Matchers.containsString;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class AuthTest extends BaseTest {

  @MockBean
  private VoluntaryService voluntaryService;

  @MockBean
  private UserService service;

  @MockBean
  private AuthenticationManager manager;

  @MockBean
  private TokenServiceConfig tokenService;

  @Test
  void testSignUpSuccess() throws Exception {
    // Given
    User mockUser = createUserEntity(UUID.randomUUID());
    SignupUserRequest requestUser = createRequestSignupVoluntary(mockUser);
    ResponseUser expectedResponse = new ResponseUser(mockUser);
    var authenticationToken = new UsernamePasswordAuthenticationToken(requestUser.username(), requestUser.password());

    when(service.createUser(requestUser)).thenReturn(mockUser);

    var mockAuthentication = mock(Authentication.class);
    when(mockAuthentication.getPrincipal()).thenReturn(mockUser);
    when(manager.authenticate(authenticationToken)).thenReturn(mockAuthentication);

    String mockTokenJWT = "mocked-jwt-token";
    when(tokenService.generateToken(mockUser)).thenReturn(mockTokenJWT);

    // When & Then
    mockMvc.perform(post("/user/signup")
            .contentType(MediaType.APPLICATION_JSON)
            .content(toJson(requestUser)))
        .andExpect(status().isCreated())
        .andExpect(header().string("Location",
            containsString("/user/signup/" + mockUser.getId().toString())))
        .andExpect(content().json(toJson(expectedResponse)));

    // Verify interactions
    verify(service, times(1)).createUser(requestUser);
    verify(manager, times(1)).authenticate(authenticationToken);
    verify(tokenService, times(1)).generateToken(mockUser);
    verifyNoMoreInteractions(service);
    verifyNoMoreInteractions(manager);
    verifyNoMoreInteractions(tokenService);
  }

  @Test
  void testLoginSuccess() throws Exception {
    // Given
    User mockUser = createUserEntity(UUID.randomUUID());
    LoginUserRequest requestVoluntary = createRequestLoginVoluntary(mockUser);
    var authenticationToken = new UsernamePasswordAuthenticationToken(requestVoluntary.username(), requestVoluntary.password());
    ResponseUser expectedResponse = new ResponseUser(mockUser);

    var mockAuthentication = mock(Authentication.class);
    when(mockAuthentication.getPrincipal()).thenReturn(mockUser);
    when(manager.authenticate(authenticationToken)).thenReturn(mockAuthentication);

    String mockTokenJWT = "mocked-jwt-token";
    when(tokenService.generateToken(mockUser)).thenReturn(mockTokenJWT);

    // When & Then
    mockMvc.perform(post("/user/login")
            .contentType(MediaType.APPLICATION_JSON)
            .content(toJson(requestVoluntary)))
        .andExpect(status().isOk())
        .andExpect(content().json(toJson(expectedResponse)));

    // Verify interactions
    verify(manager, times(1)).authenticate(authenticationToken);
    verify(tokenService, times(1)).generateToken(mockUser);
    verifyNoMoreInteractions(manager);
    verifyNoMoreInteractions(tokenService);
  }

  @Test
  void testUserCheckSuccess() throws Exception {
    // Given
    UUID mockUserUuid = UUID.randomUUID();

    User mockUser = createUserEntity(mockUserUuid);
    ResponseUser expectedResponse = new ResponseUser(mockUser);
    Authentication authentication = new UsernamePasswordAuthenticationToken(
        mockUser,
        null,
        mockUser.getAuthorities()
    );

    SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
    securityContext.setAuthentication(authentication);
    SecurityContextHolder.setContext(securityContext);

    // When & Then
    mockMvc.perform(get("/user/check"))
        .andExpect(status().isOk())
        .andExpect(content().json(toJson(expectedResponse)));

    // Verify interactions
    verifyNoMoreInteractions(tokenService);
    verifyNoMoreInteractions(manager);
    verifyNoMoreInteractions(service);
  }

  @Test
  void testLogoutSuccess() throws Exception {
    // Given
    String mockJwt = "mocked-jwt-token";
    Cookie authCookie = new Cookie("auth", mockJwt);

    // When & Then
    mockMvc.perform(post("/user/logout")
            .cookie(authCookie))
        .andExpect(status().isNoContent())
        .andExpect(cookie().value("auth", ""))
        .andExpect(cookie().maxAge("auth", 0));

    // Verify interactions
    verifyNoMoreInteractions(tokenService);
    verifyNoMoreInteractions(service);
    verifyNoMoreInteractions(manager);
  }
}