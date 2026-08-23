package com.santander.financevoice.domain;

import java.time.LocalDateTime;
import java.util.List;

public interface TransactionRepository {

    FinancialTransaction save(FinancialTransaction transaction);

    List<FinancialTransaction> findAll();

    List<FinancialTransaction> findAllByCategory(Category category);

    List<FinancialTransaction> findAllBetween(LocalDateTime start, LocalDateTime end);
}
