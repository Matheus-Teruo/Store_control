package com.storecontrol.backend.config.security.permission;

import org.springframework.http.HttpMethod;

public record EndpointRule(
    HttpMethod method,
    String pattern,
    AccessScope scope
) {
}