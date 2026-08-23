package com.santander.financevoice.application;

import com.santander.financevoice.domain.Category;
import com.santander.financevoice.domain.FinancialTransaction;
import com.santander.financevoice.domain.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record TransactionOutput(
        UUID id,
        String description,
        BigDecimal amount,
        Category category,
        TransactionType type,
        LocalDateTime createdAt
) {
    public static TransactionOutput from(FinancialTransaction transaction) {
        return new TransactionOutput(
                transaction.id(),
                transaction.description(),
                transaction.amount(),
                transaction.category(),
                transaction.type(),
                transaction.createdAt()
        );
    }
}
