package co.com.bankinc.card.management.modules.card.api;

import co.com.bankinc.card.management.crosscutting.domain.dtos.CardBalanceRequest;
import co.com.bankinc.card.management.crosscutting.domain.dtos.CardDto;
import co.com.bankinc.card.management.crosscutting.domain.dtos.CardEnrollRequest;
import co.com.bankinc.card.management.crosscutting.domain.exceptions.EntityNotFoundException;
import co.com.bankinc.card.management.modules.card.usecase.CardUseCase;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CardController.class)
class CardControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CardUseCase cardUseCase;

    @Autowired
    private ObjectMapper objectMapper;

    private CardDto cardDto;

    @BeforeEach
    void setUp() {
        cardDto = CardDto.builder()
                .cardId("1234567890123456")
                .productId("123456")
                .holderName("Test User")
                .expirationDate(LocalDate.now().plusYears(3))
                .balance(BigDecimal.valueOf(1000))
                .active(true)
                .blocked(false)
                .build();
    }

    @Test
    void generateCardNumber_Success() throws Exception {
        when(cardUseCase.generateCardNumber(anyString())).thenReturn("1234567890123456");

        mockMvc.perform(get("/card/123456/number"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Número de tarjeta generado exitosamente"))
                .andExpect(jsonPath("$.data").value("1234567890123456"));
    }

    @Test
    void enrollCard_Success() throws Exception {
        CardEnrollRequest request = new CardEnrollRequest();
        request.setCardId("1234567890123456");

        when(cardUseCase.enrollCard(anyString())).thenReturn(cardDto);

        mockMvc.perform(post("/card/enroll")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Tarjeta activada exitosamente"))
                .andExpect(jsonPath("$.data.cardId").value("1234567890123456"));
    }

    @Test
    void enrollCard_CardNotFound() throws Exception {
        CardEnrollRequest request = new CardEnrollRequest();
        request.setCardId("1234567890123456");

        when(cardUseCase.enrollCard(anyString())).thenThrow(new EntityNotFoundException("Tarjeta no encontrada"));

        mockMvc.perform(post("/card/enroll")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isNotFound());
    }

    @Test
    void blockCard_Success() throws Exception {
        CardDto blockedCard = CardDto.builder()
                .cardId("1234567890123456")
                .blocked(true)
                .build();

        when(cardUseCase.blockCard(anyString())).thenReturn(blockedCard);

        mockMvc.perform(delete("/card/1234567890123456"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Tarjeta bloqueada exitosamente"))
                .andExpect(jsonPath("$.data.blocked").value(true));
    }

    @Test
    void rechargeBalance_Success() throws Exception {
        CardBalanceRequest request = new CardBalanceRequest();
        request.setCardId("1234567890123456");
        request.setBalance(BigDecimal.valueOf(500));

        CardDto updatedCard = CardDto.builder()
                .cardId("1234567890123456")
                .balance(BigDecimal.valueOf(1500))
                .build();

        when(cardUseCase.rechargeBalance(anyString(), any(BigDecimal.class))).thenReturn(updatedCard);

        mockMvc.perform(post("/card/balance")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Saldo recargado exitosamente"));
    }

    @Test
    void restBalance_Success() throws Exception {
        CardBalanceRequest request = new CardBalanceRequest();
        request.setCardId("1234567890123456");
        request.setBalance(BigDecimal.valueOf(200));

        when(cardUseCase.restBalance(anyString(), any(BigDecimal.class))).thenReturn(cardDto);

        mockMvc.perform(post("/card/rest-balance")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.message").value("Saldo quitado exitosamente"));
    }

    @Test
    void getBalance_Success() throws Exception {
        when(cardUseCase.getBalance(anyString())).thenReturn(cardDto);

        mockMvc.perform(get("/card/balance/1234567890123456"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.balance").value(1000));
    }

    @Test
    void getBalance_CardNotFound() throws Exception {
        when(cardUseCase.getBalance(anyString())).thenThrow(new EntityNotFoundException("Tarjeta no encontrada"));

        mockMvc.perform(get("/card/balance/1234567890123456"))
                .andExpect(status().isNotFound());
    }
}