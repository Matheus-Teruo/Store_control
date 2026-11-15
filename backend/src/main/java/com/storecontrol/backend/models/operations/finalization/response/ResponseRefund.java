package com.storecontrol.backend.models.operations.finalization.response;

import com.storecontrol.backend.models.customers.response.ResponseSummaryCustomer;
import com.storecontrol.backend.models.operations.finalization.Refund;
import com.storecontrol.backend.models.users.response.ResponseSummaryVoluntary;

import java.math.BigDecimal;
import java.util.UUID;

public record ResponseRefund(
    UUID uuid,
    BigDecimal refundValue,
    String refundTimestamp,
    ResponseSummaryCustomer summaryCustomer,
    ResponseSummaryVoluntary summaryVoluntary
) {

  public ResponseRefund(Refund refund) {
    this(refund.getUuid(),
        refund.getRefundValue(),
        refund.getRefundTimestamp().toString(),
        new ResponseSummaryCustomer(refund.getCustomer()),
        new ResponseSummaryVoluntary(refund.getVoluntary())
    );
  }
}
