package co.com.bankinc.card.management.crosscutting.domain.dtos;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionPurchaseRequest {

    @NotBlank(message = "El ID de tarjeta es requerido")
    @Pattern(regexp = "\\d{16}", message = "El ID de tarjeta debe tener 16 dígitos")
    private String cardId;

    @NotNull(message = "El precio es requerido")
    @DecimalMin(value = "0.01", message = "El precio debe ser mayor a cero")
    private BigDecimal price;
}
