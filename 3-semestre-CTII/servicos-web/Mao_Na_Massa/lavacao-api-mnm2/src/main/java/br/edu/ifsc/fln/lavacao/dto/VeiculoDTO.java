// Pacote dos DTOs
package br.edu.ifsc.fln.lavacao.dto;

// Lombok
import lombok.Getter;
import lombok.Setter;

// DTO de SAÍDA para veículos: devolve cor, modelo e proprietário completos,
// assim quem consulta não precisa fazer mais três requisições para entender o veículo.
@Getter
@Setter
public class VeiculoDTO {

    // Identificador
    private Integer id;

    // Placa (sempre em maiúsculas e sem hífen)
    private String placa;

    // Observações
    private String observacoes;

    // Cor completa
    private CorDTO cor;

    // Modelo completo (com marca e motor)
    private ModeloDTO modelo;

    // Dono do veículo
    private ClienteDTO proprietario;
}
