// Pacote dos DTOs
package br.edu.ifsc.fln.lavacao.dto;

// Bean Validation
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
// Lombok
import lombok.Getter;
import lombok.Setter;

// DTO de ENTRADA para cores
@Getter
@Setter
public class CorInputDTO {

    // Nome obrigatório, de 3 a 40 caracteres
    @NotBlank(message = "O nome da cor é obrigatório")
    @Size(min = 3, max = 40, message = "O nome da cor deve ter entre 3 e 40 caracteres")
    private String nome;
}
