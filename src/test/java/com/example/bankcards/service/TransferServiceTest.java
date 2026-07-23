package com.example.bankcards.service;

import com.example.bankcards.dto.TransferRequest;
import com.example.bankcards.dto.TransferResponse;
import com.example.bankcards.entity.CardEntity;
import com.example.bankcards.entity.CardStatus;
import com.example.bankcards.entity.TransferEntity;
import com.example.bankcards.entity.UserEntity;
import com.example.bankcards.mapper.TransferMapper;
import com.example.bankcards.repository.CardRepository;
import com.example.bankcards.repository.TransferRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TransferServiceTest {

    @Mock
    private TransferRepository transferRepository;

    @Mock
    private CardRepository cardRepository;

    @Mock
    private TransferMapper transferMapper;

    @InjectMocks
    private TransferService transferService;

    private UserEntity user;
    private CardEntity fromCard;
    private CardEntity toCard;
    private TransferRequest transferRequest;
    private TransferResponse transferResponse;
    private TransferEntity transferEntity;

    @BeforeEach
    void setUp() {
        user = UserEntity.builder()
                .id(1L)
                .username("testuser")
                .build();

        fromCard = CardEntity.builder()
                .cardId(1L)
                .number("1111111111111111")
                .status(CardStatus.ACTIVE)
                .balance(BigDecimal.valueOf(1000))
                .user(user)
                .build();

        toCard = CardEntity.builder()
                .cardId(2L)
                .number("2222222222222222")
                .status(CardStatus.ACTIVE)
                .balance(BigDecimal.valueOf(100))
                .user(user)
                .build();

        transferRequest = new TransferRequest(
                1L,
                2L,
                BigDecimal.valueOf(100),
                "Test transfer"
        );

        transferEntity = TransferEntity.builder()
                .id(1L)
                .fromCard(fromCard)
                .toCard(toCard)
                .amount(BigDecimal.valueOf(100))
                .description("Test transfer")
                .build();

        transferResponse = new TransferResponse(
                1L,
                "**** **** **** 1111",
                "**** **** **** 2222",
                BigDecimal.valueOf(100),
                null,
                null,
                "Test transfer"
        );
    }

    @Test
    void transferBetweenMyCards_shouldTransferMoney_whenAllConditionsMet() {
        when(cardRepository.findById(1L)).thenReturn(Optional.of(fromCard));
        when(cardRepository.findById(2L)).thenReturn(Optional.of(toCard));
        when(transferRepository.save(any(TransferEntity.class))).thenReturn(transferEntity);
        when(transferMapper.toDto(any(TransferEntity.class))).thenReturn(transferResponse);

        TransferResponse response = transferService.transferBetweenMyCards(transferRequest, user);

        assertThat(response).isNotNull();
        assertThat(fromCard.getBalance()).isEqualByComparingTo(BigDecimal.valueOf(900));
        assertThat(toCard.getBalance()).isEqualByComparingTo(BigDecimal.valueOf(200));
    }
}