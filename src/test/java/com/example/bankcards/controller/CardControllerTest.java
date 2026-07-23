package com.example.bankcards.controller;

import com.example.bankcards.dto.CardRequest;
import com.example.bankcards.dto.CardResponse;
import com.example.bankcards.entity.CardStatus;
import com.example.bankcards.entity.UserEntity;
import com.example.bankcards.mapper.CardMapper;
import com.example.bankcards.repository.CardRepository;
import com.example.bankcards.repository.UserRepository;
import com.example.bankcards.service.CardService;
import com.example.bankcards.util.CardNumberUtil;
import com.example.bankcards.util.EncryptionUtil;
import com.example.bankcards.util.JwtUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CardController.class)
@WithMockUser(roles = "ADMIN")
@AutoConfigureMockMvc(addFilters = false)
class CardControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CardService cardService;

    @MockBean
    private JwtUtil jwtUtil;

    @MockBean
    private CardRepository cardRepository;

    @MockBean
    private CardMapper cardMapper;

    @MockBean
    private EncryptionUtil encryptionUtil;

    @MockBean
    private CardNumberUtil cardNumberUtil;

    @MockBean
    private UserRepository userRepository;

    private CardRequest cardRequest;
    private CardResponse cardResponse;
    private UserEntity user;

    @BeforeEach
    void setUp() {
        user = UserEntity.builder()
                .id(1L)
                .username("testuser")
                .build();

        cardRequest = new CardRequest("Test Card", 1L);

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
    void createCardForUser_shouldReturnCreatedCard_whenAdminCreatesCard() throws Exception {
        when(cardService.createCardForUser(any(CardRequest.class), anyLong()))
                .thenReturn(cardResponse);

        mockMvc.perform(post("/api/cards/admin")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cardRequest)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Test Card"))
                .andExpect(jsonPath("$.status").value("ACTIVE"));
    }

    @Test
    void getAllCards_shouldReturnPageOfCards() throws Exception {
        Page<CardResponse> cardPage = new PageImpl<>(List.of(cardResponse));

        when(cardService.getAllCards(any(Pageable.class)))
                .thenReturn(cardPage);

        mockMvc.perform(get("/api/cards/admin/all")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.content[0].name").value("Test Card"));
    }

    @Test
    void blockCardByAdmin_shouldReturnNoContent_whenCardBlocked() throws Exception {
        doNothing().when(cardService).blockCardByAdmin(anyLong());

        mockMvc.perform(patch("/api/cards/admin/1/block"))
                .andExpect(status().isNoContent());
    }

    @Test
    void deleteCardByAdmin_shouldReturnNoContent_whenCardDeleted() throws Exception {
        doNothing().when(cardService).deleteCardByAdmin(anyLong());

        mockMvc.perform(delete("/api/cards/admin/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser(roles = "USER")
    void createCardForMe_shouldReturnCreatedCard_whenUserCreatesCard() throws Exception {
        when(cardService.createCard(any(CardRequest.class), any(UserEntity.class)))
                .thenReturn(cardResponse);

        mockMvc.perform(post("/api/cards/me")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(cardRequest)))
                .andExpect(status().isCreated());
    }

    @Test
    @WithMockUser(roles = "USER")
    void getMyCards_shouldReturnPageOfCards() throws Exception {
        Page<CardResponse> cardPage = new PageImpl<>(List.of(cardResponse));

        when(cardService.getMyCards(any(Pageable.class), any(UserEntity.class)))
                .thenReturn(cardPage);

        mockMvc.perform(get("/api/cards/me")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk());
    }

    @Test
    @WithMockUser(roles = "USER")
    void blockMyCard_shouldReturnNoContent_whenCardBlocked() throws Exception {
        doNothing().when(cardService).blockMyCard(anyLong(), any(UserEntity.class));

        mockMvc.perform(patch("/api/cards/me/1/block"))
                .andExpect(status().isNoContent());
    }

    @Test
    @WithMockUser(roles = "USER")
    void getMyCardBalance_shouldReturnBalance() throws Exception {
        when(cardService.getMyCardBalance(anyLong(), any(UserEntity.class)))
                .thenReturn(BigDecimal.valueOf(1000));

        mockMvc.perform(get("/api/cards/me/1/balance"))
                .andExpect(status().isOk());
    }
}