package com.storecontrol.backend.config.cors;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import lombok.RequiredArgsConstructor;
import java.util.Arrays;

@Configuration
@EnableConfigurationProperties(CorsProperties.class)
@RequiredArgsConstructor
public class CorsConfigure implements WebMvcConfigurer {

  private final CorsProperties props;

  @Override
  public void addCorsMappings(CorsRegistry registry) {
    if (props.allowedOrigins() == null || props.allowedOrigins().isBlank()) return;

    String[] origins = Arrays
      .stream(props.allowedOrigins().split(","))
      .map(String::trim)
      .filter(string -> !string.isEmpty())
      .map(origin -> origin.endsWith("/") ? origin.substring(0, origin.length() -1) : origin)
      .toArray(String[]::new);
    
    if (origins.length == 0) return;

    registry.addMapping("/**")
        .allowedOrigins(origins)
        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS", "HEAD", "TRACE", "CONNECT")
        .allowedHeaders("Content-Type", "Accept", "Accept-Language")
        .allowCredentials(true);
  }
}
