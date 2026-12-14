// Pacote de domínio
package br.edu.ifsc.fln.lavacao.model.domain;

// LocalDate guarda só a data (dia/mês/ano), sem horário
import java.time.LocalDate;

// Anotações JPA
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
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
// Cada Cliente vira uma linha da tabela
@Entity
// Nome da tabela: "cliente"
@Table(name = "cliente")
public class Cliente {

    // O id é o critério de igualdade
    @EqualsAndHashCode.Include
    // Chave primária
    @Id
    // Auto incremento feito pelo banco
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Nome do cliente: obrigatório, até 100 caracteres
    @Column(nullable = false, length = 100)
    private String nome;

    // Celular como String (não como número) porque tem parênteses, espaço e hífen: "(48) 98888-4321"
    @Column(length = 20)
    private String celular;

    // E-mail: até 100 caracteres e sem repetição entre clientes
    @Column(length = 100, unique = true)
    private String email;

    // name = "data_cadastro" deixa explícito o nome da coluna (padrão "snake_case" do banco)
    // nullable = false -> todo cliente precisa ter data de cadastro
    // updatable = false -> depois de gravada, a data NUNCA é alterada por um UPDATE
    @Column(name = "data_cadastro", nullable = false, updatable = false)
    private LocalDate dataCadastro;

    // @PrePersist = "gatilho" da JPA executado automaticamente um instante ANTES do INSERT.
    // Assim a data de cadastro é preenchida pela própria entidade, e não por quem a chamou.
    @PrePersist
    private void aoCadastrar() {
        // Só preenche se ninguém tiver informado uma data antes
        if (dataCadastro == null) {
            // Usa a data de hoje do servidor
            dataCadastro = LocalDate.now();
        }
    }
}
