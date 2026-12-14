// Pacote dos DTOs
package br.edu.ifsc.fln.lavacao.dto;

// Lombok
import lombok.Getter;
import lombok.Setter;

// DTO de SAÍDA: o que a API DEVOLVE quando mostra uma marca.
// Sem validações: são dados que já saíram do banco, já validados.
@Getter
@Setter
public class MarcaDTO {

    // Identificador gerado pelo banco
    private Integer id;

    // Nome da marca
    private String nome;
}
