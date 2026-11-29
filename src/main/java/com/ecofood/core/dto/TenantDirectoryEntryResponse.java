package com.ecofood.core.dto;

import com.fasterxml.jackson.annotation.JsonUnwrapped;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

/**
 * One row of the "Tenant" sub-tab directory (TenantService.listTenantDirectoryEntries):
 * the tenant's own TenantResponse — unwrapped, so the JSON keeps exactly the
 * same flat field names as before — plus the row's parent for the "Belongs
 * to" column. Composes TenantResponse instead of copying its fields, so the
 * cross-module tenant read shape does not grow directory-only fields.
 */
@Data
@AllArgsConstructor
@Builder
public class TenantDirectoryEntryResponse {

  /** parentRelation: the row is a sub-tenant of its parent (MASTER_TENANT relation). */
  public static final String RELATION_SUB_TENANT = "SUB_TENANT";
  /** parentRelation: the row is a Regional Enterprise owned by its parent Enterprise. */
  public static final String RELATION_REGIONAL_ENTERPRISE = "REGIONAL_ENTERPRISE";

  @JsonUnwrapped
  private TenantResponse tenant;

  /** Null for a top-level tenant. */
  private String parentTenantId;

  private String parentTenantName;

  /** RELATION_SUB_TENANT or RELATION_REGIONAL_ENTERPRISE; null for a top-level tenant. */
  private String parentRelation;
}
