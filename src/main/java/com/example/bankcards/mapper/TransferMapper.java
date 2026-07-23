package com.example.bankcards.mapper;

import com.example.bankcards.dto.TransferResponse;
import com.example.bankcards.entity.TransferEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TransferMapper {

    TransferResponse toDto(TransferEntity transfer);
}