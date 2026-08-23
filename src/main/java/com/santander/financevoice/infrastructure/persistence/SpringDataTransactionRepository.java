package com.santander.financevoice.infrastructure.persistence;

import com.santander.financevoice.domain.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface SpringDataTransactionRepository extends JpaRepository<JpaTransactionEntity, UUID> {

    List<JpaTransactionEntity> findAllByCategoryOrderByCreatedAtDesc(Category category);

    List<JpaTransactionEntity> findAllByCreatedAtGreaterThanEqualAndCreatedAtLessThanOrderByCreatedAtDesc(
            LocalDateTime start,
            LocalDateTime end
    );
}
