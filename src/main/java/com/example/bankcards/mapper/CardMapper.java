package com.example.bankcards.mapper;

import com.example.bankcards.dto.CardRequest;
import com.example.bankcards.dto.CardResponse;
import com.example.bankcards.entity.CardEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface CardMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "number", ignore = true)
    @Mapping(target = "expiration", expression = "java(LocalDate.now().plusMonths(36))")
    @Mapping(target = "status", constant = "ACTIVE")
    @Mapping(target = "balance", constant = "0")
    @Mapping(target = "createdAt", expression = "java(LocalDateTime.now())")
    @Mapping(target = "updatedAt", expression = "java(LocalDateTime.now())")
    @Mapping(target = "user", ignore = true)
    CardEntity toEntity(CardRequest card);

    @Mapping(target = "number", expression = "java(com.example.bankcards.util.CardMaskUtil.maskCardNumber(card.getCardNumber()))")
    CardResponse toDto(CardEntity card);
}
