package com.santander.financevoice.infrastructure.http;

import com.santander.financevoice.domain.Category;
import com.santander.financevoice.domain.TransactionType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record CreateTransactionRequest(
        @NotBlank
        @Size(max = 120)
        String description,

        @NotNull
        @DecimalMin(value = "0.01")
        BigDecimal amount,

        @NotNull
        Category category,

        @NotNull
        TransactionType type
) {
}
