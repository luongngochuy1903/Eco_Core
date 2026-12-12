package com.ecofood.core.client;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

import com.ecofood.core.dto.*;
import com.ecofood.core.enums.*;
import com.ecofood.core.service.*;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.*;

class ProductClientsTest {
  @Test void queryClientDelegatesIncludingApprovedVersionForProposition() {
    ProductQueryService service = mock(ProductQueryService.class);
    CoreProductQueryClient client = new CoreProductQueryClient(service);
    Pageable pageable = PageRequest.of(0, 20);
    Page<ProductResponse> page = Page.empty(pageable);
    ProductResponse response = mock(ProductResponse.class);
    List<ProductVersionResponse> versions = List.of(new ProductVersionResponse(1, 0L, ProductStatusEnum.APPROVED, "Milk", null, null));
    when(service.list("milk", ProductTypeEnum.STANDALONE, ProductStatusEnum.APPROVED, pageable)).thenReturn(page);
    when(service.getById("p")).thenReturn(response);
    when(service.versions("p")).thenReturn(versions);
    when(service.getApprovedVersion("p", 1)).thenReturn(response);
    when(service.getVersion("p",1)).thenReturn(response);
    when(service.processes("p")).thenReturn(List.of());
    assertThat(client.list("milk", ProductTypeEnum.STANDALONE, ProductStatusEnum.APPROVED, pageable)).isSameAs(page);
    assertThat(client.getById("p")).isSameAs(response);
    assertThat(client.versions("p")).isSameAs(versions);
    assertThat(client.getApprovedVersion("p", 1)).isSameAs(response);
    assertThat(client.getVersion("p",1)).isSameAs(response);
    assertThat(client.processes("p")).isEmpty();
  }
}
