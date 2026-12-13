package com.ecofood.core.client;

import com.ecofood.core.service.CustomerInvitationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.stereotype.Service;

/** Cross-module entry point to CustomerInvitationService. */
@Service
@RequiredArgsConstructor
public class CoreCustomerInvitationClient {
  private final CustomerInvitationService invitations;

  public void queue(MongoOperations session, String tenantId, String customerId, String email) {
    invitations.queue(session, tenantId, customerId, email);
  }
}
