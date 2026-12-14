// Pacote dos DTOs
package br.edu.ifsc.fln.lavacao.dto;

// Lombok
import lombok.Getter;
import lombok.Setter;

// DTO de SAÍDA para cores
@Getter
@Setter
public class CorDTO {

    // Identificador
    private Integer id;

    // Nome da cor
    private String nome;
}
