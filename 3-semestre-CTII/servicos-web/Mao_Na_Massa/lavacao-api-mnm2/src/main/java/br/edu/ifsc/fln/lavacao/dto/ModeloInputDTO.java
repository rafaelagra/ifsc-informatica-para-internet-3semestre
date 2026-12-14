// Pacote dos DTOs
package br.edu.ifsc.fln.lavacao.dto;

// Enum das categorias
import br.edu.ifsc.fln.lavacao.model.domain.ECategoria;
// Bean Validation
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
// Lombok
import lombok.Getter;
import lombok.Setter;

// DTO de ENTRADA para modelos. JSON esperado:
// { "descricao": "Onix", "marca": { "id": 1 }, "categoria": "MEDIO",
//   "motor": { "potencia": 116, "tipoCombustivel": "FLEX" } }
@Getter
@Setter
public class ModeloInputDTO {

    // Descrição obrigatória, até 80 caracteres
    @NotBlank(message = "A descrição do modelo é obrigatória")
    @Size(min = 2, max = 80, message = "A descrição deve ter entre 2 e 80 caracteres")
    private String descricao;

    // Marca obrigatória. @Valid manda o validador "entrar" no objeto e checar o id dele também
    @NotNull(message = "A marca é obrigatória")
    @Valid
    private ReferenciaDTO marca;

    // Categoria obrigatória: PEQUENO, MEDIO, GRANDE, MOTO ou PADRAO
    @NotNull(message = "A categoria é obrigatória")
    private ECategoria categoria;

    // Motor obrigatório, e seus campos também são validados (@Valid)
    @NotNull(message = "O motor é obrigatório")
    @Valid
    private MotorDTO motor;
}
