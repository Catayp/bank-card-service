package co.com.bankinc.card.management.modules.card.api;

import co.com.bankinc.card.management.crosscutting.domain.dtos.CardBalanceRequest;
import co.com.bankinc.card.management.crosscutting.domain.dtos.CardDto;
import co.com.bankinc.card.management.crosscutting.domain.dtos.CardEnrollRequest;
import co.com.bankinc.card.management.crosscutting.domain.responses.ApiResponse;
import co.com.bankinc.card.management.modules.card.usecase.CardUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for card operations.
 */
@RestController
@RequestMapping("/card")
@RequiredArgsConstructor
@Tag(name = "Card Management", description = "APIs for card operations")
public class CardController {

    private final CardUseCase cardUseCase;

    @GetMapping("/{productId}/number")
    @Operation(summary = "Generate card number", description = "Generates a new card number for the given product ID")
    public ResponseEntity<ApiResponse<String>> generateCardNumber(@PathVariable String productId) {
        String cardNumber = cardUseCase.generateCardNumber(productId);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Número de tarjeta generado exitosamente", cardNumber));
    }

    @PostMapping("/enroll")
    @Operation(summary = "Activate card", description = "Activates a card for use")
    public ResponseEntity<ApiResponse<CardDto>> enrollCard(@Valid @RequestBody CardEnrollRequest request) {
        CardDto card = cardUseCase.enrollCard(request.getCardId());
        return ResponseEntity.ok(ApiResponse.success("Tarjeta activada exitosamente", card));
    }

    @DeleteMapping("/{cardId}")
    @Operation(summary = "Block card", description = "Blocks a card")
    public ResponseEntity<ApiResponse<CardDto>> blockCard(@PathVariable String cardId) {
        CardDto card = cardUseCase.blockCard(cardId);
        return ResponseEntity.ok(ApiResponse.success("Tarjeta bloqueada exitosamente", card));
    }

    @PostMapping("/balance")
    @Operation(summary = "Recharge balance", description = "Recharges the balance of a card")
    public ResponseEntity<ApiResponse<CardDto>> rechargeBalance(@Valid @RequestBody CardBalanceRequest request) {
        CardDto card = cardUseCase.rechargeBalance(request.getCardId(), request.getBalance());
        return ResponseEntity.ok(ApiResponse.success("Saldo recargado exitosamente", card));
    }

    @PostMapping("/rest-balance")
    @Operation(summary = "Recharge balance", description = "Recharges the balance of a card")
    public ResponseEntity<ApiResponse<CardDto>> rechargeRestBalance(@RequestBody CardBalanceRequest request) {
        CardDto card = cardUseCase.restBalance(request.getCardId(), request.getBalance());
        return ResponseEntity.ok(ApiResponse.success("Saldo quitado exitosamente", card));
    }

    @GetMapping("/balance/{cardId}")
    @Operation(summary = "Get balance", description = "Gets the balance of a card")
    public ResponseEntity<ApiResponse<CardDto>> getBalance(@PathVariable String cardId) {
        CardDto card = cardUseCase.getBalance(cardId);
        return ResponseEntity.ok(ApiResponse.success(card));
    }
}
