package com.example.bankcards.mapper;

import com.example.bankcards.dto.TransferResponse;
import com.example.bankcards.entity.TransferEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TransferMapper {
    @Mapping(target = "fromCardNumber", expression = "java(maskCardNumber(com.example.bankcards.util.CardMaskUtil.maskCardNumber(card.getCardNumber()))")
    @Mapping(target = "toCardNumber", expression = "java(maskCardNumber(com.example.bankcards.util.CardMaskUtil.maskCardNumber(card.getCardNumber()))")
    TransferResponse toDto(TransferEntity transfer);

}
