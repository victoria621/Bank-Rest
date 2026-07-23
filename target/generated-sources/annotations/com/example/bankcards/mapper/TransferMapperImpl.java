package com.example.bankcards.mapper;

import com.example.bankcards.dto.TransferResponse;
import com.example.bankcards.entity.TransferEntity;
import com.example.bankcards.entity.TransferStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-23T16:09:47+0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.20 (Microsoft)"
)
@Component
public class TransferMapperImpl implements TransferMapper {

    @Override
    public TransferResponse toDto(TransferEntity transfer) {
        if ( transfer == null ) {
            return null;
        }

        Long id = null;
        BigDecimal amount = null;
        LocalDateTime transferDate = null;
        String description = null;

        id = transfer.getId();
        amount = transfer.getAmount();
        transferDate = transfer.getTransferDate();
        description = transfer.getDescription();

        String fromCardNumber = null;
        String toCardNumber = null;
        TransferStatus status = null;

        TransferResponse transferResponse = new TransferResponse( id, fromCardNumber, toCardNumber, amount, transferDate, status, description );

        return transferResponse;
    }
}
