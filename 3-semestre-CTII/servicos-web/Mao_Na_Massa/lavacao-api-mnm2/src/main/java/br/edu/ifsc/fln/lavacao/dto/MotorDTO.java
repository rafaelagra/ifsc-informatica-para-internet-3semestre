// Pacote dos DTOs
package br.edu.ifsc.fln.lavacao.dto;

// Enum dos combustíveis
import br.edu.ifsc.fln.lavacao.model.domain.ETipoCombustivel;
// Bean Validation
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
// Lombok
import lombok.Getter;
import lombok.Setter;

// DTO do motor, usado tanto na ENTRADA quanto na SAÍDA do modelo
// (os dados são os mesmos nos dois sentidos, então um DTO só basta).
@Getter
@Setter
public class MotorDTO {

    // Potência obrigatória, entre 1 e 2000 cv
    @NotNull(message = "A potência é obrigatória")
    @Positive(message = "A potência deve ser maior que zero")
    @Max(value = 2000, message = "A potência deve ser no máximo 2000 cv")
    private Integer potencia;

    // Tipo de combustível obrigatório: GASOLINA, ETANOL, FLEX, DIESEL, GNV ou OUTRO
    @NotNull(message = "O tipo de combustível é obrigatório")
    private ETipoCombustivel tipoCombustivel;
}
