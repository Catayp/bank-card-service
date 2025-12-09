package co.com.bankinc.card.management.crosscutting.domain.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CardDto {

    private String cardId;
    private String productId;
    private String holderName;
    private LocalDate expirationDate;
    private BigDecimal balance;
    private boolean active;
    private boolean blocked;
}
