package com.santander.financevoice.infrastructure.persistence;

import com.santander.financevoice.domain.Category;
import com.santander.financevoice.domain.FinancialTransaction;
import com.santander.financevoice.domain.TransactionType;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "financial_transactions")
public class JpaTransactionEntity {

    @Id
    private UUID id;

    @Column(nullable = false, length = 120)
    private String description;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private Category category;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TransactionType type;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    protected JpaTransactionEntity() {
    }

    public JpaTransactionEntity(FinancialTransaction transaction) {
        this.id = transaction.id();
        this.description = transaction.description();
        this.amount = transaction.amount();
        this.category = transaction.category();
        this.type = transaction.type();
        this.createdAt = transaction.createdAt();
    }

    public FinancialTransaction toDomain() {
        return new FinancialTransaction(id, description, amount, category, type, createdAt);
    }

    public UUID getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Category getCategory() {
        return category;
    }

    public TransactionType getType() {
        return type;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
