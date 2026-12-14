// Pacote dos DTOs: os "formulários" de entrada e saída da API
package br.edu.ifsc.fln.lavacao.dto;

// Bean Validation: campo obrigatório
import jakarta.validation.constraints.NotNull;
// Bean Validation: número maior que zero
import jakarta.validation.constraints.Positive;
// Lombok
import lombok.Getter;
import lombok.Setter;

// DTO usado para APONTAR para um registro que já existe, informando só o id.
// No JSON fica assim: "marca": { "id": 1 }  (mesmo formato do Mão na Massa 1)
@Getter
@Setter
public class ReferenciaDTO {

    // O id é obrigatório e precisa ser positivo
    @NotNull(message = "O id é obrigatório")
    @Positive(message = "O id deve ser maior que zero")
    private Integer id;
}
