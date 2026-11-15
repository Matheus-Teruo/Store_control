package com.storecontrol.backend.models.users.response;

import java.util.UUID;

import com.storecontrol.backend.models.users.Voluntary;

public record ResponseVoluntary(
    UUID uuid,
    ResponseSummaryFunction summaryFunction,
    String voluntaryRole
) {

  public ResponseVoluntary(Voluntary voluntary) {
    this(voluntary.getUuid(),
        voluntary.getFunction() != null ? new ResponseSummaryFunction(voluntary.getFunction()) : null,
        voluntary.getVoluntaryRole().toString()
    );
  }
}
