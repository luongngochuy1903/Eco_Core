package com.ecofood.core.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

/** One accepted Invoice as the Business Dashboard needs it; all amounts are line totals in {@code currency}. */
public record DashboardSale(String invoiceId, String tenantId, Instant receivedAt, String currency, List<Line> lines) {
  public record Line(String propositionId, String productId, String productName, long quantity, BigDecimal revenue,
      BigDecimal ingredientCost, BigDecimal packagingCost, BigDecimal laborCost, BigDecimal operationCost,
      BigDecimal marketingFee, BigDecimal platformCost, boolean costed) {}
}
