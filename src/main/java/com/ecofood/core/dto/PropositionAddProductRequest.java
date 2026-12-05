package com.ecofood.core.dto;

import jakarta.validation.constraints.*;

/** Appends one more Product to an existing Proposition's product list — additive only, no removal. */
public record PropositionAddProductRequest(@NotBlank String productId) {}
