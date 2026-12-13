package com.ecofood.core.dto;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

/** The stored exchange rates at one moment: how many units of each currency make one US dollar. */
public record CurrencyRates(Map<String, BigDecimal> unitsPerUsd) {
  /** Used by every country whose own currency has no rate. */
  public static final String FALLBACK = "USD";

  public List<String> codes() {
    return unitsPerUsd.keySet().stream().sorted().toList();
  }

  /** The currency of an ISO country when a rate is stored for it, else {@link #FALLBACK}. */
  public String forCountry(String country) {
    if (country == null || country.isBlank()) return FALLBACK;
    var currency = Currency.getInstance(new Locale("", country.trim().toUpperCase(Locale.ROOT)));
    return currency != null && unitsPerUsd.containsKey(currency.getCurrencyCode())
        ? currency.getCurrencyCode() : FALLBACK;
  }

  /** Empty when a rate is missing; an amount is never relabelled without converting it. */
  public Optional<BigDecimal> convert(BigDecimal amount, String from, String to) {
    if (amount == null || from == null || to == null) return Optional.empty();
    if (from.equals(to)) return Optional.of(amount);
    var source = unitsPerUsd.get(from);
    var target = unitsPerUsd.get(to);
    if (source == null || target == null || source.signum() <= 0 || target.signum() <= 0) return Optional.empty();
    return Optional.of(amount.multiply(target)
        .divide(source, Currency.getInstance(to).getDefaultFractionDigits(), RoundingMode.HALF_UP));
  }
}
