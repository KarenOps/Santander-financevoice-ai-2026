package com.santander.financevoice.application;

import com.santander.financevoice.domain.Category;
import com.santander.financevoice.domain.TransactionRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListTransactionsUseCase {

    private final TransactionRepository repository;

    public ListTransactionsUseCase(TransactionRepository repository) {
        this.repository = repository;
    }

    @Tool(name = "list-all-transactions", description = "Lista todas as transações financeiras.")
    public List<TransactionOutput> listAll() {
        return repository.findAll().stream()
                .map(TransactionOutput::from)
                .toList();
    }

    @Tool(
            name = "list-transactions-by-category",
            description = "Lista transações financeiras filtradas por categoria."
    )
    public List<TransactionOutput> listByCategory(
            @ToolParam(description = "Categoria da transação") Category category
    ) {
        return repository.findAllByCategory(category).stream()
                .map(TransactionOutput::from)
                .toList();
    }
}
