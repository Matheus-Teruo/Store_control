package com.storecontrol.backend.config.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.storecontrol.backend.config.security.event.EventContextFilter;
import com.storecontrol.backend.config.security.event.EventManagementAuthorizationManager;
import com.storecontrol.backend.config.security.event.EventVolunteerAuthorizationManager;
import com.storecontrol.backend.config.security.handler.CustomAccessDeniedHandler;
import com.storecontrol.backend.config.security.handler.CustomAuthenticationEntryPoint;
import com.storecontrol.backend.config.security.permission.EndpointRule;
import com.storecontrol.backend.config.security.permission.SecurityRules;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfigurations {

  private final SecurityFilter securityFilter;
  private final EventContextFilter eventContextFilter;
  private final EventVolunteerAuthorizationManager eventVolunteerAuthManager;
  private final EventManagementAuthorizationManager eventManagementAuthManager;
  private final CustomAuthenticationEntryPoint authenticationEntryPoint;
  private final CustomAccessDeniedHandler accessDeniedHandler;

  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    return http.cors(Customizer.withDefaults())
        .csrf(AbstractHttpConfigurer::disable)
        .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .exceptionHandling(ex -> {
          ex.authenticationEntryPoint(authenticationEntryPoint);
          ex.accessDeniedHandler(accessDeniedHandler);
        })
        .authorizeHttpRequests(req -> {
          
          req.requestMatchers("/error").permitAll();
          req.requestMatchers(HttpMethod.OPTIONS,
              "/**").permitAll();

          for (EndpointRule rule : SecurityRules.RULES) {
                switch (rule.scope()) {
                    case PUBLIC -> req.requestMatchers(rule.method(), rule.pattern()).permitAll();
                    case AUTHENTICATED -> req.requestMatchers(rule.method(), rule.pattern()).authenticated();
                    case EVENT_VOLUNTEER -> req.requestMatchers(rule.method(), rule.pattern())
                            .access(eventVolunteerAuthManager);
                    case EVENT_MANAGEMENT -> req.requestMatchers(rule.method(), rule.pattern())
                            .access(eventManagementAuthManager);
                    case GLOBAL_MANAGEMENT -> req.requestMatchers(rule.method(), rule.pattern())
                            .hasAnyRole("MANAGEMENT", "ADMIN");
                    case GLOBAL_ADMIN -> req.requestMatchers(rule.method(), rule.pattern())
                            .hasRole("ADMIN");
                }
            }

        })
        .addFilterBefore(securityFilter, UsernamePasswordAuthenticationFilter.class)
        .addFilterAfter(eventContextFilter, SecurityFilter.class)
        .build();
  }

  @Bean
  public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
    return configuration.getAuthenticationManager();
  }

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }
}
