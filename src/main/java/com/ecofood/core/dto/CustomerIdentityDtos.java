package com.ecofood.core.dto;

public final class CustomerIdentityDtos {
  private CustomerIdentityDtos() {}
  public record LoginConfig(String tenantId, String realm, String clientId, boolean registrationEnabled) {}
  public record Bootstrap(String accessToken, String tenantId, boolean register) {}
  /** The buyer of a sale, as submitted on an invoice by {@code sellerTenantId}. */
  public record Buyer(String sellerTenantId, String email, String firstName, String lastName) {}
  /** A Customer account to create; {@code tenantId} is the customer portal Tenant it belongs to. */
  public record NewCustomer(String id, String tenantId, String email, String firstName, String lastName) {}
}
