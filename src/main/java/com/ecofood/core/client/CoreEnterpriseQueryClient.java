package com.ecofood.core.client;

import com.ecofood.core.dto.EnterpriseResponse;
import com.ecofood.core.service.EnterpriseQueryService;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/** Cross-module entry point to EnterpriseQueryService — e.g. userACL calls this, never enterprise's package directly. */
@Service
@RequiredArgsConstructor
public class CoreEnterpriseQueryClient {

  private final EnterpriseQueryService enterpriseQueryService;

  public EnterpriseResponse getById(String enterpriseId) {
    return enterpriseQueryService.getById(enterpriseId);
  }

  public List<String> ownedEnterpriseIds(String enterpriseId) {
    return enterpriseQueryService.ownedEnterpriseIds(enterpriseId);
  }

  public List<String> dashboardChildEnterpriseIds(String enterpriseId) {
    return enterpriseQueryService.dashboardChildEnterpriseIds(enterpriseId);
  }

  public Map<String, List<String>> dashboardChildEnterpriseIds(Collection<String> enterpriseIds) {
    return enterpriseQueryService.dashboardChildEnterpriseIds(enterpriseIds);
  }
}
