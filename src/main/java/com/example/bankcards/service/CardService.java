package com.example.bankcards.service;

import com.example.bankcards.dto.CardRequest;
import com.example.bankcards.dto.CardResponse;
import com.example.bankcards.entity.CardEntity;
import com.example.bankcards.entity.CardStatus;
import com.example.bankcards.entity.UserEntity;
import com.example.bankcards.exception.CardNotFoundException;
import com.example.bankcards.exception.UserNotFoundException;
import com.example.bankcards.mapper.CardMapper;
import com.example.bankcards.repository.CardRepository;
import com.example.bankcards.repository.UserRepository;
import com.example.bankcards.util.CardNumberUtil;
import com.example.bankcards.util.EncryptionUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;


@Service
@RequiredArgsConstructor
public class CardService {

    private final CardRepository cardRepository;
    private final CardMapper cardMapper;
    private final EncryptionUtil encryptionUtil;
    private final CardNumberUtil cardNumberUtil;
    private final UserRepository userRepository;

    @Transactional
    public CardResponse createCard(CardRequest card, UserEntity user) {
        CardEntity cardEntity = cardMapper.toEntity(card);
        cardEntity.setUser(user);
        String cardNumber = cardNumberUtil.generateCardNumber();
        cardEntity.setNumber(encryptionUtil.encrypt(cardNumber));

        cardEntity.setExpiration(LocalDate.now().plusMonths(36));
        cardEntity.setStatus(CardStatus.ACTIVE);
        cardEntity.setBalance(BigDecimal.ZERO);

        cardEntity.setCreatedAt(LocalDateTime.now());
        cardEntity.setUpdatedAt(LocalDateTime.now());

        CardEntity savedCardEntity = cardRepository.save(cardEntity);
        return cardMapper.toDto(savedCardEntity);
    }

    public Page<CardResponse> getAllCards(Pageable pageable) {
        Page<CardEntity> cardEntities = cardRepository.findAll(pageable);
        return  cardEntities.map(cardMapper::toDto);
    }

    public void blockCardByAdmin(Long cardId){
        CardEntity cardEntity = cardRepository.findById(cardId).orElseThrow(
                () -> new CardNotFoundException("Card not found with id: " + cardId)
        );
            cardEntity.setStatus(CardStatus.BLOCKED);
            cardRepository.save(cardEntity);
    }

    public void activateCardByAdmin(Long cardId){
        CardEntity cardEntity = cardRepository.findById(cardId).orElseThrow(
                () -> new CardNotFoundException("Card not found with id: " + cardId)
        );
        cardEntity.setStatus(CardStatus.ACTIVE);
        cardRepository.save(cardEntity);
    }

    @Transactional
    public void deleteCardByAdmin(Long cardId){
        CardEntity cardEntity = cardRepository.findById(cardId).orElseThrow(
                () -> new CardNotFoundException("Card not found with id: " + cardId)
        );
        cardRepository.delete(cardEntity);
    }

    public Page<CardResponse> getMyCards(Pageable pageable,UserEntity user) {
        Page<CardEntity> cardEntities = cardRepository.findByUser(user,pageable);
        return  cardEntities.map(cardMapper::toDto);
    }

    @Transactional
    public void blockMyCard(Long cardId,UserEntity user){
        CardEntity cardEntity = cardRepository.findByCardIdAndUser(cardId,user).orElseThrow(
                () -> new CardNotFoundException("Card not found with id: " + cardId)
        );
            cardEntity.setStatus(CardStatus.BLOCKED);
        cardRepository.save(cardEntity);
    }

    public BigDecimal getMyCardBalance(Long cardId,UserEntity user){
        CardEntity cardEntity = cardRepository.findByCardIdAndUser(cardId, user)
                .orElseThrow(() -> new CardNotFoundException("Card not found or not owned"));

        return cardEntity.getBalance();
    }

    @Transactional
    public CardResponse createCardForUser(CardRequest request, Long userId) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        return createCard(request, user);
    }

}
