// Pacote de domínio
package br.edu.ifsc.fln.lavacao.model.domain;

// Anotações JPA usadas no mapeamento
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
// Anotações Lombok
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

// Gera os getters
@Getter
// Gera os setters
@Setter
// equals/hashCode baseados apenas no id
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
// Cada objeto Cor vira uma linha da tabela
@Entity
// Nome da tabela: "cor"
@Table(name = "cor")
public class Cor {

    // O id é o critério de igualdade
    @EqualsAndHashCode.Include
    // Chave primária
    @Id
    // Auto incremento feito pelo banco
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Nome da cor (ex.: "Prata Metálico"): obrigatório, até 40 caracteres e sem repetição
    @Column(nullable = false, length = 40, unique = true)
    private String nome;
}
