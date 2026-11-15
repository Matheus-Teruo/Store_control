package com.storecontrol.backend.models.users.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateVoluntaryRequest(
    @NotBlank (message = "{request.validation.signupVoluntary.associationKey.notBlank}")
    @Size(min = 3, message = "{request.validation.signupVoluntary.associationKey.size}")
    @Pattern (regexp = "^[\\p{L}\\p{N}]*$", message = "{request.validation.signupVoluntary.associationKey.pattern}")
    String associationKey
) {
}
