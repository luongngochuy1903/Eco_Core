package com.ecofood.core.client;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;
import com.ecofood.core.dto.*;
import com.ecofood.core.enums.*;
import com.ecofood.core.service.*;
import jakarta.validation.Validation;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class PropositionContractsTest {
    @Test
    void actualMetricsSerializeTenantAndCurrencyWhileLegacyConstructorsRemainCompatible() throws Exception {
        var mapper = new com.fasterxml.jackson.databind.ObjectMapper();
        var row = new EconomicMetricsRequest(11, 2026, new BigDecimal("2"), new BigDecimal("100"),
                BigDecimal.ZERO, new BigDecimal("50"), null, new BigDecimal("200"), "partner", "USD");
        var json = mapper.readTree(mapper.writeValueAsString(row));
        assertThat(json.get("tenantId").asText()).isEqualTo("partner");
        assertThat(json.get("currency").asText()).isEqualTo("USD");
        assertThat(mapper.readValue(mapper.writeValueAsString(row), EconomicMetricsRequest.class)).isEqualTo(row);
        var legacy = new EconomicMetricsRequest(null, 2026, null, null, null, null, 4, BigDecimal.ZERO);
        assertThat(mapper.readTree(mapper.writeValueAsString(legacy)).has("tenantId")).isFalse();
    }
    @Test
    void quarterlyRevenueValidatesPeriodsAndKeepsLegacyMonthsReadable() {
        try (var factory = Validation.buildDefaultValidatorFactory()) {
            var validator = factory.getValidator();
            assertThat(
                            validator.validate(
                                    new EconomicMetricsRequest(
                                            null,
                                            2026,
                                            null,
                                            null,
                                            null,
                                            null,
                                            4,
                                            new BigDecimal("0.01"))))
                    .isEmpty();
            assertThat(
                            validator.validate(
                                    new EconomicMetricsRequest(11, 2026, null, null, null, null)))
                    .isEmpty();
            assertThat(
                            validator.validate(
                                    new EconomicMetricsRequest(
                                            null, 2026, null, null, null, null, 5, BigDecimal.ONE)))
                    .isNotEmpty();
            assertThat(
                            validator.validate(
                                    new EconomicMetricsRequest(
                                            11, 2026, null, null, null, null, 4, BigDecimal.ONE)))
                    .isNotEmpty();
            assertThat(
                            validator.validate(
                                    new EconomicMetricsRequest(
                                            null,
                                            2026,
                                            null,
                                            null,
                                            null,
                                            null,
                                            null,
                                            BigDecimal.ONE)))
                    .isNotEmpty();
            assertThat(
                            validator.validate(
                                    new EconomicMetricsRequest(
                                            null,
                                            2026,
                                            null,
                                            null,
                                            null,
                                            null,
                                            4,
                                            new BigDecimal("-1"))))
                    .isNotEmpty();
        }
    }

    @Test
    void planStatusesKeepTheirOrder() {
        assertThat(PlanStatusEnum.values())
                .containsExactly(
                        PlanStatusEnum.DRAFT,
                        PlanStatusEnum.PENDING_REVIEW,
                        PlanStatusEnum.APPROVED,
                        PlanStatusEnum.REJECTED);
    }

    @Test
    void coreClientsDelegateWithoutPersistenceOrBusinessLogic() {
        var query = mock(PropositionQueryService.class);
        var reads = new CorePropositionQueryClient(query);
        reads.getById("p");
        verify(query).getById("p");
    }
}
