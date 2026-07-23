package com.example.bankcards.service;

import com.example.bankcards.dto.CardRequest;
import com.example.bankcards.dto.CardResponse;
import com.example.bankcards.entity.CardEntity;
import com.example.bankcards.entity.CardStatus;
import com.example.bankcards.entity.UserEntity;
import com.example.bankcards.mapper.CardMapper;
import com.example.bankcards.repository.CardRepository;
import com.example.bankcards.util.CardNumberUtil;
import com.example.bankcards.util.EncryptionUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CardServiceTest {

    @Mock
    private CardRepository cardRepository;

    @Mock
    private CardMapper cardMapper;

    @Mock
    private EncryptionUtil encryptionUtil;

    @Mock
    private CardNumberUtil cardNumberUtil;

    @InjectMocks
    private CardService cardService;

    private UserEntity user;
    private CardRequest cardRequest;
    private CardEntity cardEntity;
    private CardResponse cardResponse;

    @BeforeEach
    void setUp() {
        user = UserEntity.builder()
                .id(1L)
                .username("testuser")
                .build();

        cardRequest = new CardRequest("Test Card", 1L);

        cardEntity = CardEntity.builder()
                .cardId(1L)
                .number("encryptedNumber")
                .name("Test Card")
                .expiration(LocalDate.now().plusMonths(36))
                .status(CardStatus.ACTIVE)
                .balance(BigDecimal.ZERO)
                .user(user)
                .build();

        cardResponse = new CardResponse(
                1L,
                "**** **** **** 1234",
                "Test Card",
                LocalDate.now().plusMonths(36),
                CardStatus.ACTIVE,
                BigDecimal.ZERO
        );
    }

    @Test
    void createCard_shouldReturnCardResponse_whenCardCreated() {
        when(cardMapper.toEntity(any(CardRequest.class))).thenReturn(cardEntity);
        when(cardNumberUtil.generateCardNumber()).thenReturn("1234567890123456");
        when(encryptionUtil.encrypt(anyString())).thenReturn("encryptedNumber");
        when(cardRepository.save(any(CardEntity.class))).thenReturn(cardEntity);
        when(cardMapper.toDto(any(CardEntity.class))).thenReturn(cardResponse);

        CardResponse response = cardService.createCard(cardRequest, user);

        assertThat(response).isNotNull();
        assertThat(response.name()).isEqualTo("Test Card");
        assertThat(response.status()).isEqualTo(CardStatus.ACTIVE);
        verify(cardRepository, times(1)).save(any(CardEntity.class));
    }

    @Test
    void blockCardByAdmin_shouldBlockCard_whenCardExists() {
        when(cardRepository.findById(anyLong())).thenReturn(Optional.of(cardEntity));

        cardService.blockCardByAdmin(1L);

        assertThat(cardEntity.getStatus()).isEqualTo(CardStatus.BLOCKED);
        verify(cardRepository, times(1)).save(cardEntity);
    }

    @Test
    void blockCardByAdmin_shouldThrowException_whenCardNotFound() {
        when(cardRepository.findById(anyLong())).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> cardService.blockCardByAdmin(1L));
        verify(cardRepository, never()).save(any(CardEntity.class));
    }

    @Test
    void getMyCards_shouldReturnPageOfCards() {
        Pageable pageable = mock(Pageable.class);
        Page<CardEntity> cardPage = new PageImpl<>(List.of(cardEntity));

        when(cardRepository.findByUser(any(UserEntity.class), any(Pageable.class))).thenReturn(cardPage);
        when(cardMapper.toDto(any(CardEntity.class))).thenReturn(cardResponse);

        Page<CardResponse> response = cardService.getMyCards(pageable, user);

        assertThat(response).isNotNull();
        assertThat(response.getContent()).hasSize(1);
        assertThat(response.getContent().get(0).name()).isEqualTo("Test Card");
    }
}