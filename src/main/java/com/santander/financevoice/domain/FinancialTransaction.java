package com.santander.financevoice.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public record FinancialTransaction(
        UUID id,
        String description,
        BigDecimal amount,
        Category category,
        TransactionType type,
        LocalDateTime createdAt
) {

    public FinancialTransaction {
        Objects.requireNonNull(id, "id não pode ser nulo");
        Objects.requireNonNull(description, "description não pode ser nula");
        Objects.requireNonNull(amount, "amount não pode ser nulo");
        Objects.requireNonNull(category, "category não pode ser nula");
        Objects.requireNonNull(type, "type não pode ser nulo");
        Objects.requireNonNull(createdAt, "createdAt não pode ser nulo");

        if (description.isBlank()) {
            throw new IllegalArgumentException("A descrição é obrigatória.");
        }

        if (amount.signum() <= 0) {
            throw new IllegalArgumentException("O valor deve ser maior que zero.");
        }
    }

    public static FinancialTransaction create(
            String description,
            BigDecimal amount,
            Category category,
            TransactionType type
    ) {
        return new FinancialTransaction(
                UUID.randomUUID(),
                description.trim(),
                amount,
                category,
                type,
                LocalDateTime.now()
        );
    }
}
