package com.santander.financevoice.domain;

import java.math.BigDecimal;

public record FinancialSummary(
        BigDecimal income,
        BigDecimal expenses,
        BigDecimal balance,
        long transactionCount
) {
}
