package com.storecontrol.backend.models.users.response;

import java.util.UUID;

import com.storecontrol.backend.models.users.Voluntary;

public record ResponseSummaryVoluntary(
    UUID uuid,
    UUID associationUuid,
    String functionName,
    String voluntaryRole
) {

  public ResponseSummaryVoluntary(Voluntary voluntary) {
    this(voluntary.getUuid(),
        voluntary.getAssociationUuid(),
        voluntary.getFunction() != null ? voluntary.getFunction().getFunctionName() : null,
        voluntary.getVoluntaryRole().toString()
    );
  }
}
