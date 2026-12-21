package com.ecofood.core.service;
import com.ecofood.core.dto.DashboardInvoice;
import java.util.Set;
import org.springframework.data.domain.Page;
public interface DashboardInvoiceQueryService {
  com.ecofood.core.dto.DashboardInvoiceDetail dashboardDetail(String tenant, String id);
  Page<DashboardInvoice> dashboard(String tenant, Set<String> ids, int page, int size);
  Page<DashboardInvoice> dashboard(java.util.Map<String, Set<String>> tenants, int page, int size);
  /** Accepted sales of the given Tenants received in [from, to). Callers authorize the Tenants first. */
  java.util.List<com.ecofood.core.dto.DashboardSale> sales(Set<String> tenants, java.time.Instant from, java.time.Instant to);
}
