package com.storecontrol.backend.models.operations.purchases.response;

import com.storecontrol.backend.models.customers.response.ResponseSummaryCustomer;
import com.storecontrol.backend.models.operations.purchases.Purchase;
import com.storecontrol.backend.models.users.response.ResponseSummaryVoluntary;

import java.util.List;
import java.util.UUID;

public record ResponsePurchase(
    UUID uuid,
    Boolean onOrder,
    Boolean reversal,
    UUID standUuid,
    String purchaseTimestamp,
    List<ResponseItem> items,
    ResponseSummaryCustomer summaryCustomer,
    ResponseSummaryVoluntary summaryVoluntary
) {

  public ResponsePurchase(Purchase purchase) {
    this(
        purchase.getUuid(),
        purchase.isOnOrder(),
        purchase.isReversal(),
        purchase.getStandUuid(),
        purchase.getPurchaseTimestamp().toString(),
        purchase.getItems().stream().map(ResponseItem::new).toList(),
        new ResponseSummaryCustomer(purchase.getCustomer()),
        new ResponseSummaryVoluntary(purchase.getVoluntary())
    );
  }
}
