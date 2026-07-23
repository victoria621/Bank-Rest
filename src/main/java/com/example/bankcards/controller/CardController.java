package com.example.bankcards.controller;

import com.example.bankcards.dto.CardRequest;
import com.example.bankcards.dto.CardResponse;
import com.example.bankcards.entity.UserEntity;
import com.example.bankcards.service.CardService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;


@RestController
@RequestMapping("/api/cards")
@RequiredArgsConstructor
@Tag(name = "Cards", description = "Управление банковскими картами")
@SecurityRequirement(name = "bearerAuth")
public class CardController {
    private final CardService cardService;
    private static final Logger log = LoggerFactory.getLogger(CardController.class);

    @PostMapping("/admin")
    public ResponseEntity<CardResponse> createCardForUser(@RequestBody CardRequest request) {
        log.info("Admin creating card for user id: {}", request.userId());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(cardService.createCardForUser(request, request.userId()));
    }

    @GetMapping("/admin/all")
    public ResponseEntity<Page<CardResponse>> getAllCard(Pageable pageable) {
        log.info("Admin getting all cards");
        Page<CardResponse> page = cardService.getAllCards(pageable);
        return ResponseEntity.ok(cardService.getAllCards(pageable));
    }

    @PatchMapping("/admin/{cardId}/block")
    public ResponseEntity<Void> blockCard(@PathVariable Long cardId) {
        log.info("Admin blocking card: {}", cardId);
        cardService.blockCardByAdmin(cardId);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/admin/{cardId}/activate")
    public ResponseEntity<Void> activateCard(
            @PathVariable Long cardId
    ){
        log.info("Activate card");
        cardService.activateCardByAdmin(cardId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/admin/{cardId}")
    public ResponseEntity<Void> deleteCard(@PathVariable Long cardId) {
        log.info("Admin deleting card: {}", cardId);
        cardService.deleteCardByAdmin(cardId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/me")
    public ResponseEntity<CardResponse> createCardForMe(
            @RequestBody CardRequest request,
            @AuthenticationPrincipal UserEntity currentUser
    ) {
        log.info("User creating card for themselves");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(cardService.createCard(request, currentUser));
    }

    @GetMapping("/me")
    public ResponseEntity<Page<CardResponse>> getMyCards(
            @AuthenticationPrincipal UserEntity currentUser,
            @PageableDefault(size = 10, sort = "createdAt") Pageable pageable
    ) {
        log.info("User getting their cards");
        return ResponseEntity.ok(cardService.getMyCards(pageable, currentUser));
    }

    @PatchMapping("/me/{cardId}/block")
    public ResponseEntity<Void> blockMyCard(
            @PathVariable Long cardId,
            @AuthenticationPrincipal UserEntity currentUser
    ) {
        log.info("User blocking card: {}", cardId);
        cardService.blockMyCard(cardId, currentUser);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/me/{cardId}/balance")
    public ResponseEntity<BigDecimal> getMyCardBalance(
            @PathVariable Long cardId,
            @AuthenticationPrincipal UserEntity currentUser
    ) {
        log.info("User getting balance for card: {}", cardId);
        return ResponseEntity.ok(cardService.getMyCardBalance(cardId, currentUser));
    }


}
