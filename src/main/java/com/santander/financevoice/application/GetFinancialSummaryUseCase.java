package com.santander.financevoice.application;

import com.santander.financevoice.domain.FinancialSummary;
import com.santander.financevoice.domain.FinancialTransaction;
import com.santander.financevoice.domain.TransactionRepository;
import com.santander.financevoice.domain.TransactionType;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class GetFinancialSummaryUseCase {

    private final TransactionRepository repository;

    public GetFinancialSummaryUseCase(TransactionRepository repository) {
        this.repository = repository;
    }

    @Tool(
            name = "get-financial-summary",
            description = "Calcula receitas, despesas, saldo e quantidade total de transações."
    )
    public FinancialSummary execute() {
        return summarize(repository.findAll());
    }

    static FinancialSummary summarize(List<FinancialTransaction> transactions) {
        var income = transactions.stream()
                .filter(t -> t.type() == TransactionType.INCOME)
                .map(FinancialTransaction::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        var expenses = transactions.stream()
                .filter(t -> t.type() == TransactionType.EXPENSE)
                .map(FinancialTransaction::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new FinancialSummary(
                income,
                expenses,
                income.subtract(expenses),
                transactions.size()
        );
    }
}
