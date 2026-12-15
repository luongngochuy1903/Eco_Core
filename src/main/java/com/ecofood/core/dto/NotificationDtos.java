package com.ecofood.core.dto;

import java.util.List;

public final class NotificationDtos {
  private NotificationDtos() {}
  public record RetryRequest(boolean acknowledgeDuplicateRisk) {}
  public record Page<T>(List<T> content, int page, int size, boolean hasNext) {}
}
