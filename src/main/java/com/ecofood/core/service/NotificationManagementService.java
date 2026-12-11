package com.ecofood.core.service;

import com.ecofood.core.dto.NotificationDtos;
import com.ecofood.core.dto.NotificationView;

import java.time.Instant;
import java.util.Map;

/** Public module contract. Implementations and persistence belong to backend main. */
public interface NotificationManagementService {
  Map<String, Object> capabilities();
  NotificationDtos.Page<? extends NotificationView> history(String event, String status, Instant from, Instant to, int page, int size);
  NotificationView detail(String id);
  NotificationView retry(String id, NotificationDtos.RetryRequest input);
}
