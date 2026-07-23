package com.example.bankcards.mapper;

import com.example.bankcards.dto.CardRequest;
import com.example.bankcards.dto.CardResponse;
import com.example.bankcards.entity.CardEntity;
import com.example.bankcards.util.CardMaskUtil;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring")
public abstract class CardMapper {

    @Autowired
    protected CardMaskUtil cardMaskUtil;

    @Mapping(target = "cardId", ignore = true)
    @Mapping(target = "number", ignore = true)
    @Mapping(target = "expiration", expression = "java(java.time.LocalDate.now().plusMonths(36))")
    @Mapping(target = "status", constant = "ACTIVE")
    @Mapping(target = "balance", constant = "0")
    @Mapping(target = "createdAt", expression = "java(java.time.LocalDateTime.now())")
    @Mapping(target = "updatedAt", expression = "java(java.time.LocalDateTime.now())")
    @Mapping(target = "user", ignore = true)
    public abstract CardEntity toEntity(CardRequest request);

    public CardResponse toDto(CardEntity card) {
        if (card == null) {
            return null;
        }
        String maskedNumber = cardMaskUtil.maskCardNumber(card.getNumber());
        return new CardResponse(
                card.getCardId(),
                maskedNumber,
                card.getName(),
                card.getExpiration(),
                card.getStatus(),
                card.getBalance()
        );
    }
}