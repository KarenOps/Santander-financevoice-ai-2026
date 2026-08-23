package com.santander.financevoice.infrastructure.http;

import com.santander.financevoice.application.CreateTransactionUseCase;
import com.santander.financevoice.application.GetFinancialSummaryUseCase;
import com.santander.financevoice.application.GetMonthlySummaryUseCase;
import com.santander.financevoice.application.ListTransactionsUseCase;
import com.santander.financevoice.application.TransactionOutput;
import com.santander.financevoice.domain.Category;
import com.santander.financevoice.domain.FinancialSummary;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final CreateTransactionUseCase createTransactionUseCase;
    private final ListTransactionsUseCase listTransactionsUseCase;
    private final GetFinancialSummaryUseCase getFinancialSummaryUseCase;
    private final GetMonthlySummaryUseCase getMonthlySummaryUseCase;

    public TransactionController(
            CreateTransactionUseCase createTransactionUseCase,
            ListTransactionsUseCase listTransactionsUseCase,
            GetFinancialSummaryUseCase getFinancialSummaryUseCase,
            GetMonthlySummaryUseCase getMonthlySummaryUseCase
    ) {
        this.createTransactionUseCase = createTransactionUseCase;
        this.listTransactionsUseCase = listTransactionsUseCase;
        this.getFinancialSummaryUseCase = getFinancialSummaryUseCase;
        this.getMonthlySummaryUseCase = getMonthlySummaryUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransactionOutput create(@Valid @RequestBody CreateTransactionRequest request) {
        return createTransactionUseCase.execute(
                request.description(),
                request.amount(),
                request.category(),
                request.type()
        );
    }

    @GetMapping
    public List<TransactionOutput> listAll() {
        return listTransactionsUseCase.listAll();
    }

    @GetMapping("/category/{category}")
    public List<TransactionOutput> listByCategory(@PathVariable Category category) {
        return listTransactionsUseCase.listByCategory(category);
    }

    @GetMapping("/summary")
    public FinancialSummary summary() {
        return getFinancialSummaryUseCase.execute();
    }

    @GetMapping("/summary/{year}/{month}")
    public FinancialSummary monthlySummary(@PathVariable int year, @PathVariable int month) {
        return getMonthlySummaryUseCase.execute(year, month);
    }
}
