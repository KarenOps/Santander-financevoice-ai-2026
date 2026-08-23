package com.santander.financevoice.infrastructure.persistence;

import com.santander.financevoice.domain.Category;
import com.santander.financevoice.domain.FinancialTransaction;
import com.santander.financevoice.domain.TransactionRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public class JpaTransactionRepositoryAdapter implements TransactionRepository {

    private final SpringDataTransactionRepository repository;

    public JpaTransactionRepositoryAdapter(SpringDataTransactionRepository repository) {
        this.repository = repository;
    }

    @Override
    public FinancialTransaction save(FinancialTransaction transaction) {
        return repository.save(new JpaTransactionEntity(transaction)).toDomain();
    }

    @Override
    public List<FinancialTransaction> findAll() {
        return repository.findAll(Sort.by(Sort.Direction.DESC, "createdAt")).stream()
                .map(JpaTransactionEntity::toDomain)
                .toList();
    }

    @Override
    public List<FinancialTransaction> findAllByCategory(Category category) {
        return repository.findAllByCategoryOrderByCreatedAtDesc(category).stream()
                .map(JpaTransactionEntity::toDomain)
                .toList();
    }

    @Override
    public List<FinancialTransaction> findAllBetween(LocalDateTime start, LocalDateTime end) {
        return repository
                .findAllByCreatedAtGreaterThanEqualAndCreatedAtLessThanOrderByCreatedAtDesc(start, end)
                .stream()
                .map(JpaTransactionEntity::toDomain)
                .toList();
    }
}
