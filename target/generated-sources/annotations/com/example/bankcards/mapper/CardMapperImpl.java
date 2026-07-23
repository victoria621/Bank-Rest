package com.example.bankcards.mapper;

import com.example.bankcards.dto.CardRequest;
import com.example.bankcards.entity.CardEntity;
import com.example.bankcards.entity.CardStatus;
import java.math.BigDecimal;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-23T19:26:50+0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.20 (Microsoft)"
)
@Component
public class CardMapperImpl extends CardMapper {

    @Override
    public CardEntity toEntity(CardRequest request) {
        if ( request == null ) {
            return null;
        }

        CardEntity.CardEntityBuilder cardEntity = CardEntity.builder();

        cardEntity.name( request.name() );

        cardEntity.expiration( java.time.LocalDate.now().plusMonths(36) );
        cardEntity.status( CardStatus.ACTIVE );
        cardEntity.balance( new BigDecimal( "0" ) );
        cardEntity.createdAt( java.time.LocalDateTime.now() );
        cardEntity.updatedAt( java.time.LocalDateTime.now() );

        return cardEntity.build();
    }
}
