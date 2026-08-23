package com.santander.financevoice.application;

import com.santander.financevoice.domain.Category;
import com.santander.financevoice.domain.FinancialTransaction;
import com.santander.financevoice.domain.TransactionRepository;
import com.santander.financevoice.domain.TransactionType;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class CreateTransactionUseCase {

    private final TransactionRepository repository;

    public CreateTransactionUseCase(TransactionRepository repository) {
        this.repository = repository;
    }

    @Tool(
            name = "create-transaction",
            description = "Cria uma transação financeira de entrada ou despesa."
    )
    public TransactionOutput execute(
            @ToolParam(description = "Descrição curta da transação") String description,
            @ToolParam(description = "Valor positivo da transação") BigDecimal amount,
            @ToolParam(description = "Categoria da transação") Category category,
            @ToolParam(description = "Tipo INCOME para entrada ou EXPENSE para despesa") TransactionType type
    ) {
        var transaction = FinancialTransaction.create(description, amount, category, type);
        return TransactionOutput.from(repository.save(transaction));
    }
}
