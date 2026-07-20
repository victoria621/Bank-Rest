package com.example.bankcards.repository;

import com.example.bankcards.entity.CardEntity;
import com.example.bankcards.entity.TransferEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransferRepository extends JpaRepository<TransferEntity, Long> {

    List<TransferEntity> findByFromCard(CardEntity fromCard);

    List<TransferEntity> findByToCard(CardEntity toCard);

    List<TransferEntity> findByFromCardOrToCard(CardEntity fromCard, CardEntity toCard);

    List<TransferEntity> findByFromCardAndTransferDateBetween(
            CardEntity fromCard,
            LocalDateTime start,
            LocalDateTime end
    );

    List<TransferEntity> findByToCardAndTransferDateBetween(
            CardEntity toCard,
            LocalDateTime start,
            LocalDateTime end
    );

    List<TransferEntity> findByAmountGreaterThanEqual(Double amount);

    List<TransferEntity> findByFromCardAndToCard(CardEntity fromCard, CardEntity toCard);
}