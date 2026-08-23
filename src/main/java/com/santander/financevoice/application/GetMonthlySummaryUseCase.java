package com.santander.financevoice.application;

import com.santander.financevoice.domain.FinancialSummary;
import com.santander.financevoice.domain.TransactionRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.YearMonth;

@Service
public class GetMonthlySummaryUseCase {

    private final TransactionRepository repository;

    public GetMonthlySummaryUseCase(TransactionRepository repository) {
        this.repository = repository;
    }

    @Tool(
            name = "get-monthly-summary",
            description = "Calcula o resumo financeiro de um mês específico."
    )
    public FinancialSummary execute(
            @ToolParam(description = "Ano com quatro dígitos, por exemplo 2026") int year,
            @ToolParam(description = "Mês de 1 a 12") int month
    ) {
        var yearMonth = YearMonth.of(year, month);
        LocalDateTime start = yearMonth.atDay(1).atStartOfDay();
        LocalDateTime end = yearMonth.plusMonths(1).atDay(1).atStartOfDay();

        return GetFinancialSummaryUseCase.summarize(repository.findAllBetween(start, end));
    }
}
