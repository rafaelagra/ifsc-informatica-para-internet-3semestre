// Pacote dos DTOs
package br.edu.ifsc.fln.lavacao.dto;

// Data sem horário
import java.time.LocalDate;

// Lombok
import lombok.Getter;
import lombok.Setter;

// DTO de SAÍDA para clientes (inclui id e dataCadastro, que só a API define)
@Getter
@Setter
public class ClienteDTO {

    // Identificador
    private Integer id;

    // Nome
    private String nome;

    // Celular
    private String celular;

    // E-mail
    private String email;

    // Data em que o cliente foi cadastrado (no JSON: "2026-11-24")
    private LocalDate dataCadastro;
}
