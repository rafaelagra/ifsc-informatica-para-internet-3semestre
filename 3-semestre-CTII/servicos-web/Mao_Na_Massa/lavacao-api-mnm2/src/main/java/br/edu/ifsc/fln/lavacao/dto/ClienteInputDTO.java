// Pacote dos DTOs
package br.edu.ifsc.fln.lavacao.dto;

// Bean Validation
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
// Lombok
import lombok.Getter;
import lombok.Setter;

// DTO de ENTRADA para clientes.
// Repare: NÃO existe dataCadastro aqui. O cliente da API não escolhe essa data;
// a entidade preenche sozinha com @PrePersist. É uma proteção dada pelo DTO.
@Getter
@Setter
public class ClienteInputDTO {

    // Nome obrigatório, até 100 caracteres
    @NotBlank(message = "O nome do cliente é obrigatório")
    @Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres")
    private String nome;

    // Celular obrigatório no formato (48) 99999-1234.
    // A expressão regular (regex) é um "molde" que o texto precisa encaixar:
    // \( e \) = parênteses literais; \d{2} = 2 dígitos; \d{4,5} = 4 ou 5 dígitos; \d{4} = 4 dígitos
    @NotBlank(message = "O celular é obrigatório")
    @Pattern(regexp = "^\\(\\d{2}\\) \\d{4,5}-\\d{4}$",
             message = "O celular deve estar no formato (48) 99999-1234")
    private String celular;

    // E-mail obrigatório e em formato válido (precisa de @ e domínio)
    @NotBlank(message = "O e-mail é obrigatório")
    @Email(message = "Informe um e-mail válido")
    @Size(max = 100, message = "O e-mail deve ter no máximo 100 caracteres")
    private String email;
}
