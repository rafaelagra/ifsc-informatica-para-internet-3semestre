// Pacote de domínio
package br.edu.ifsc.fln.lavacao.model.domain;

// Anotações JPA
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
// Cada Modelo vira uma linha da tabela
@Entity
// Nome da tabela: "modelo"
@Table(name = "modelo")
public class Modelo {

    // O id é o critério de igualdade
    @EqualsAndHashCode.Include
    // Chave primária
    @Id
    // Auto incremento feito pelo banco
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Descrição do modelo (ex.: "Onix Plus"): obrigatória, até 80 caracteres
    @Column(nullable = false, length = 80)
    private String descricao;

    // @ManyToOne = MUITOS modelos para UMA marca (Onix, Tracker e S10 -> Chevrolet)
    // optional = false -> todo modelo precisa ter uma marca
    @ManyToOne(optional = false)
    // Cria na tabela modelo a coluna id_marca, que é a CHAVE ESTRANGEIRA apontando para marca.id
    @JoinColumn(name = "id_marca", nullable = false)
    private Marca marca;

    // Grava a categoria como texto ("PEQUENO", "MEDIO"...)
    @Enumerated(EnumType.STRING)
    // A categoria é obrigatória e cabe em 20 caracteres
    @Column(nullable = false, length = 20)
    private ECategoria categoria;

    // @Embedded = "encaixa" aqui o objeto Motor (que é @Embeddable).
    // Resultado: a tabela modelo ganha as colunas potencia e tipo_combustivel.
    @Embedded
    private Motor motor;
}
