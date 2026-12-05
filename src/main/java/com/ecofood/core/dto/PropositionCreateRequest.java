package com.ecofood.core.dto;

import java.util.List;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

public record PropositionCreateRequest(
        @NotEmpty List<@NotBlank String> productIds,
        @NotNull @Valid PropositionDefinition definition) {}
