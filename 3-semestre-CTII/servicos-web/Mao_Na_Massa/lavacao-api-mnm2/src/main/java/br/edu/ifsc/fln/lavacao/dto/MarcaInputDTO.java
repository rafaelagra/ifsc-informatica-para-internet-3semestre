// Pacote dos DTOs
package br.edu.ifsc.fln.lavacao.dto;

// Bean Validation: texto não pode ser nulo, vazio ou só espaços
import jakarta.validation.constraints.NotBlank;
// Bean Validation: limita o tamanho do texto
import jakarta.validation.constraints.Size;
// Lombok
import lombok.Getter;
import lombok.Setter;

// DTO de ENTRADA: o que o cliente da API pode ENVIAR para criar/atualizar uma marca.
// Não tem id: quem decide o id é o banco (POST) ou a URL (PUT).
@Getter
@Setter
public class MarcaInputDTO {

    // Nome obrigatório, de 2 a 60 caracteres (mesmo limite da coluna no banco)
    @NotBlank(message = "O nome da marca é obrigatório")
    @Size(min = 2, max = 60, message = "O nome da marca deve ter entre 2 e 60 caracteres")
    private String nome;
}
