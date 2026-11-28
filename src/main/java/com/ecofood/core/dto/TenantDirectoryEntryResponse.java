package com.ecofood.core.dto;

import com.ecofood.core.enums.PartnerTypeEnum;
import com.ecofood.core.enums.TenantTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

/**
 * One row of the "Tenant" sub-tab directory (TenantService.listTenantDirectoryEntries):
 * every TenantResponse field under the same JSON names, plus the row's parent
 * for the "Belongs to" column. Kept separate from TenantResponse so the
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

  private String id;
  private String tenantName;
  private String realm;
  private String clientId;
  private String enterpriseId;
  private String domainUrl;
  private TenantTypeEnum tenantType;
  private PartnerTypeEnum partnerTypeCode;
  private ContactResponse contact;
  private String country;
  private String logoUrl;

  /** Null for a top-level tenant. */
  private String parentTenantId;

  private String parentTenantName;

  /** RELATION_SUB_TENANT or RELATION_REGIONAL_ENTERPRISE; null for a top-level tenant. */
  private String parentRelation;
}
