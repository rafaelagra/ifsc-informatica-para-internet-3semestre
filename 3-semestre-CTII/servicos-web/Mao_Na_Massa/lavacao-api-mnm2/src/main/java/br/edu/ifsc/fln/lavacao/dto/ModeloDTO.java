// Pacote dos DTOs
package br.edu.ifsc.fln.lavacao.dto;

// Enum das categorias
import br.edu.ifsc.fln.lavacao.model.domain.ECategoria;
// Lombok
import lombok.Getter;
import lombok.Setter;

// DTO de SAÍDA para modelos: mostra a marca completa (id e nome), não só o id
@Getter
@Setter
public class ModeloDTO {

    // Identificador
    private Integer id;

    // Descrição do modelo
    private String descricao;

    // Marca completa
    private MarcaDTO marca;

    // Categoria
    private ECategoria categoria;

    // Motor (potência e combustível)
    private MotorDTO motor;
}
