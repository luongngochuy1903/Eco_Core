package com.ecofood.core.service;

import com.ecofood.core.dto.CurrencyRates;

/** Public module contract, implemented by the currency module. */
public interface CurrencyService {
  CurrencyRates rates();

  /** The currency the Tenant sells and reports in, derived from its onboarding country. */
  String tenantCurrency(String tenantId);
}
