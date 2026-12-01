package com.ecofood.core.dto;
import java.util.List;
/**
 * @param expectedMetrics targets from the Proposition definition. A row with a tenantId is a
 *     distribution partner's own target; a row without one is the Proposition-level target.
 */
public record DashboardProposition(
        String id, String name,
        String currency,
        List<EconomicMetricsRequest> actualMetrics,
        List<EconomicMetricsRequest> expectedMetrics) {
    public DashboardProposition {
        actualMetrics = actualMetrics == null ? List.of() : actualMetrics;
        expectedMetrics = expectedMetrics == null ? List.of() : expectedMetrics;
    }
    public DashboardProposition(String id, String name, String currency, List<EconomicMetricsRequest> actualMetrics) {
        this(id, name, currency, actualMetrics, List.of());
    }
}
