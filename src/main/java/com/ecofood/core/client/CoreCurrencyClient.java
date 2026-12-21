package com.ecofood.core.client;

import com.ecofood.core.dto.CurrencyRates;
import com.ecofood.core.service.CurrencyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/** Cross-module entry point to CurrencyService. */
@Service
@RequiredArgsConstructor
public class CoreCurrencyClient {
  private final CurrencyService currencies;

  public CurrencyRates rates() {
    return currencies.rates();
  }

  public String tenantCurrency(String tenantId) {
    return currencies.tenantCurrency(tenantId);
  }
}
