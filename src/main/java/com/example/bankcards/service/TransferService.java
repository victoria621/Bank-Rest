package com.example.bankcards.service;

import com.example.bankcards.dto.TransferRequest;
import com.example.bankcards.dto.TransferResponse;
import com.example.bankcards.entity.CardEntity;
import com.example.bankcards.entity.CardStatus;
import com.example.bankcards.entity.TransferEntity;
import com.example.bankcards.entity.UserEntity;
import com.example.bankcards.exception.CardNotFoundException;
import com.example.bankcards.exception.InsufficientBalanceException;
import com.example.bankcards.exception.UnauthorizedAccessException;
import com.example.bankcards.mapper.TransferMapper;
import com.example.bankcards.repository.CardRepository;
import com.example.bankcards.repository.TransferRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TransferService {

    private final TransferRepository transferRepository;
    private final CardRepository cardRepository;
    private final TransferMapper transferMapper;

    @Transactional
    public TransferResponse transferBetweenMyCards(TransferRequest request, UserEntity currentUser) {

        CardEntity fromCard = cardRepository.findById(request.fromCardId())
                .orElseThrow(() -> new CardNotFoundException("Card not found with id: " + request.fromCardId()));

        if (!fromCard.getUser().getId().equals(currentUser.getId())) {
            throw new UnauthorizedAccessException("You don't own this card: " + request.fromCardId());
        }

        CardEntity toCard = cardRepository.findById(request.toCardId())
                .orElseThrow(() -> new CardNotFoundException("Card not found with id: " + request.toCardId()));

        if (!toCard.getUser().getId().equals(currentUser.getId())) {
            throw new UnauthorizedAccessException("You don't own this card: " + request.toCardId());
        }

        if (fromCard.getCardId().equals(toCard.getCardId())) {
            throw new IllegalArgumentException("Cannot transfer to the same card");
        }

        if (fromCard.getStatus() != CardStatus.ACTIVE || toCard.getStatus() != CardStatus.ACTIVE) {
            throw new IllegalStateException("Both cards must be active");
        }

        if (fromCard.getBalance().compareTo(request.amount()) < 0) {
            throw new InsufficientBalanceException("Insufficient balance on card: " + request.fromCardId());
        }

        fromCard.setBalance(fromCard.getBalance().subtract(request.amount()));
        fromCard.setUpdatedAt(LocalDateTime.now());

        toCard.setBalance(toCard.getBalance().add(request.amount()));
        toCard.setUpdatedAt(LocalDateTime.now());

        cardRepository.save(fromCard);
        cardRepository.save(toCard);

        TransferEntity transfer = TransferEntity.builder()
                .fromCard(fromCard)
                .toCard(toCard)
                .amount(request.amount())
                .transferDate(LocalDateTime.now())
                .description(request.description())
                .createdAt(LocalDateTime.now())
                .build();

        TransferEntity savedTransfer = transferRepository.save(transfer);

        return transferMapper.toDto(savedTransfer);
    }
}