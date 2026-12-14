// Pacote de domínio
package br.edu.ifsc.fln.lavacao.model.domain;

// Anotações da JPA (Jakarta Persistence): ensinam o Hibernate a transformar a classe em tabela
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
// Anotações do Lombok: geram código repetitivo na compilação
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

// Lombok: gera getId(), getNome()
@Getter
// Lombok: gera setId(...), setNome(...)
@Setter
// Lombok: gera equals() e hashCode() usando SOMENTE os campos marcados com @EqualsAndHashCode.Include
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
// JPA: esta classe é uma entidade, ou seja, cada objeto Marca vira uma LINHA no banco
@Entity
// JPA: o nome da tabela será "marca"
@Table(name = "marca")
public class Marca {

    // Este é o único campo usado para dizer se duas marcas são "a mesma"
    @EqualsAndHashCode.Include
    // Chave primária: o "RG" de cada linha da tabela
    @Id
    // IDENTITY = o próprio banco gera o número (auto incremento: 1, 2, 3...)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // nullable = false -> coluna NOT NULL (o banco recusa marca sem nome)
    // length = 60 -> VARCHAR(60) em vez do padrão VARCHAR(255)
    // unique = true -> não pode haver duas marcas com o mesmo nome
    @Column(nullable = false, length = 60, unique = true)
    private String nome;
}
