package com.ecofood.core.dto;

import com.ecofood.core.enums.DashboardPeriodEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class DashboardDtos {
  private DashboardDtos() {}
  public record Selection(String tenantId, String propositionId, String currency, int year,
                          DashboardPeriodEnum period, Integer month, Integer quarter, boolean propositionTotal, List<String> tenantIds) {
    public Selection { if (tenantIds != null) tenantIds = List.copyOf(new java.util.LinkedHashSet<>(tenantIds)); }
    public Selection(String tenantId, String propositionId, String currency, int year, DashboardPeriodEnum period, Integer month, Integer quarter, boolean propositionTotal) {
      this(tenantId, propositionId, currency, year, period, month, quarter, propositionTotal, null);
    }
    public Set<Integer> months() {
      if (period == DashboardPeriodEnum.MONTHLY) return Set.of(month);
      if (period == DashboardPeriodEnum.QUARTERLY) return Set.of(quarter * 3 - 2, quarter * 3 - 1, quarter * 3);
      return Set.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12);
    }
  }
  public record Metric(
      @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal actual,
      @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal expected,
      @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal variance,
      @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal achievementPercent,
      @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal variancePercent,
      String actualStatus, String expectedStatus, String unit, String interpretation,
      long coveredInvoices, long totalInvoices) {}
  public record Summary(Selection selection, List<String> tenantIds, Map<String, Metric> metrics,
                        Instant lastUpdatedAt, String timezone, List<String> notices) {}
  public record Option(String id, String name, boolean accessible, List<String> scopeTenantIds,
                       com.ecofood.core.enums.PartnerTypeEnum partnerType) {
    public Option(String id, String name, boolean accessible, List<String> scopeTenantIds) { this(id, name, accessible, scopeTenantIds, null); }
    public Option(String id, String name, boolean accessible) { this(id, name, accessible, accessible ? List.of(id) : List.of()); }
    public Option(String id, String name) { this(id, name, true); }
  }
  public record PropositionOption(String id, String name, List<String> tenantIds, String expectedCurrency,
                                  boolean canViewTotal) {}
  public record Filters(String currentTenantId, List<Option> tenants, List<PropositionOption> propositions,
                        List<String> currencies, List<Integer> years, boolean planFilterSupported,
                        boolean partnerComparisonAllowed) {}
  public record Breakdown(String tenantId, String propositionId, Summary summary) {}
  public record Comparison(Summary summary, List<Breakdown> byTenant, List<Breakdown> byProposition) {}
  public record Figures(
      @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal revenue,
      @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal cost,
      @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal profit,
      @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal marginPercent,
      long invoices,
      @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal averageInvoice) {}
  public record MonthFigures(int year, int month,
      @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal revenue,
      @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal cost,
      @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal profit) {}
  public record CostBreakdown(
      @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal ingredient,
      @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal packaging,
      @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal labor,
      @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal operation,
      @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal marketing,
      @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal platform) {}
  public record Ranking(String id, String name, long quantity,
      @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal revenue,
      @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal profit,
      @JsonFormat(shape = JsonFormat.Shape.STRING) BigDecimal marginPercent,
      long invoices, String imageUrl) {}
  public record Insights(Selection selection, Figures current, Figures previous, List<MonthFigures> months,
                         CostBreakdown costs, List<Ranking> stores, List<Ranking> products, List<String> notices) {}
  public record TenantAccessOptions(List<DashboardActor> tenantOptions, List<Option> selectableTenants) {}
}
