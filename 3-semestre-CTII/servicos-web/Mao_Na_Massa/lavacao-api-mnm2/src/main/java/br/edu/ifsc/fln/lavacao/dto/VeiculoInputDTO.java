// Pacote dos DTOs
package br.edu.ifsc.fln.lavacao.dto;

// Bean Validation
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
// Lombok
import lombok.Getter;
import lombok.Setter;

// DTO de ENTRADA para veículos. JSON esperado:
// { "placa": "ABC1D23", "observacoes": "...", "cor": { "id": 1 },
//   "modelo": { "id": 1 }, "proprietario": { "id": 1 } }
@Getter
@Setter
public class VeiculoInputDTO {

    // Placa obrigatória no padrão antigo (ABC-1234 ou ABC1234) ou Mercosul (ABC1D23).
    // Regex: [A-Za-z]{3} = 3 letras; -? = hífen opcional; [0-9] = 1 dígito;
    // [A-Za-z0-9] = letra (Mercosul) ou dígito (antigo); [0-9]{2} = 2 dígitos
    @NotBlank(message = "A placa é obrigatória")
    @Pattern(regexp = "^[A-Za-z]{3}-?[0-9][A-Za-z0-9][0-9]{2}$",
             message = "Placa inválida. Use o formato ABC1D23 (Mercosul) ou ABC-1234")
    private String placa;

    // Observações são opcionais (sem @NotBlank), mas têm tamanho máximo
    @Size(max = 255, message = "As observações devem ter no máximo 255 caracteres")
    private String observacoes;

    // Cor obrigatória (só o id)
    @NotNull(message = "A cor é obrigatória")
    @Valid
    private ReferenciaDTO cor;

    // Modelo obrigatório (só o id)
    @NotNull(message = "O modelo é obrigatório")
    @Valid
    private ReferenciaDTO modelo;

    // Proprietário obrigatório (só o id do cliente)
    @NotNull(message = "O proprietário é obrigatório")
    @Valid
    private ReferenciaDTO proprietario;
}
