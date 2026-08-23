package com.santander.financevoice.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class FinancialTransactionTest {

    @Test
    void shouldCreateValidTransaction() {
        var transaction = FinancialTransaction.create(
                "Mercado",
                new BigDecimal("120.50"),
                Category.FOOD,
                TransactionType.EXPENSE
        );

        assertNotNull(transaction.id());
        assertEquals("Mercado", transaction.description());
        assertEquals(new BigDecimal("120.50"), transaction.amount());
        assertEquals(Category.FOOD, transaction.category());
        assertEquals(TransactionType.EXPENSE, transaction.type());
        assertNotNull(transaction.createdAt());
    }

    @Test
    void shouldRejectZeroAmount() {
        assertThrows(
                IllegalArgumentException.class,
                () -> FinancialTransaction.create(
                        "Teste",
                        BigDecimal.ZERO,
                        Category.OTHER,
                        TransactionType.EXPENSE
                )
        );
    }
}
