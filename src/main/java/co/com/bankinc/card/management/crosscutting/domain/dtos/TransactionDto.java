package co.com.bankinc.card.management.crosscutting.domain.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionDto {

    private Long transactionId;
    private String cardId;
    private BigDecimal amount;
    private LocalDateTime transactionDate;
    private boolean cancelled;
}
