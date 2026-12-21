package com.ecofood.core.client;

import com.ecofood.core.dto.CustomerIdentityDtos;
import com.ecofood.core.service.CustomerIdentityService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.stereotype.Service;

/** Cross-module entry point to CustomerIdentityService. */
@Service
@RequiredArgsConstructor
public class CoreCustomerIdentityClient {
  private final CustomerIdentityService identities;

  public String findOrCreate(MongoOperations session, CustomerIdentityDtos.Buyer buyer) {
    return identities.findOrCreate(session, buyer);
  }
}
