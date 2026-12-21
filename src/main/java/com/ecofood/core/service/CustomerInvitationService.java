package com.ecofood.core.service;

import org.springframework.data.mongodb.core.MongoOperations;

/** Public module contract, implemented by the notification module. */
public interface CustomerInvitationService {
  /**
   * Queues the account invitation of a Customer who has no login yet, once per Customer. It is written through
   * {@code session} so it commits with the caller's transaction, and belongs to {@code tenantId} (the selling Tenant),
   * whose admins see and retry it. Delivery creates the login account first.
   */
  void queue(MongoOperations session, String tenantId, String customerId, String email);
}
