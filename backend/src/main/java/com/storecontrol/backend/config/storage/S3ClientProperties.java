package com.storecontrol.backend.config.storage;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "config.aws.s3")
public record S3ClientProperties(
    String serverUrl,
    String publicUrl,
    String region,
    String bucket,
    KeyProperties key
) {
    public record KeyProperties(
        String access,
        String secret
    ) {
    }
}
