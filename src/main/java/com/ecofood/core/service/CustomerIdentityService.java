package com.ecofood.core.service;

import com.ecofood.core.dto.CustomerIdentityDtos;
import org.springframework.data.mongodb.core.MongoOperations;

/** Public module contract. Implementations and persistence belong to backend main. */
public interface CustomerIdentityService {
  CustomerIdentityDtos.LoginConfig config(String tenantId);
  String bootstrap(CustomerIdentityDtos.Bootstrap request);
  /**
   * The id of the Customer with the buyer's email, creating the account when there is none. Writes go through
   * {@code session}, the caller's transaction.
   */
  String findOrCreate(MongoOperations session, CustomerIdentityDtos.Buyer buyer);
}
