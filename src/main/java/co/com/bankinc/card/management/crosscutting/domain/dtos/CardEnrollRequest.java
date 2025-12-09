package co.com.bankinc.card.management.crosscutting.domain.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class CardEnrollRequest {

    @NotBlank(message = "El ID de tarjeta es requerido")
    @Pattern(regexp = "\\d{16}", message = "El ID de tarjeta debe tener 16 dígitos")
    private String cardId;
}
