// Pacote de domínio
package br.edu.ifsc.fln.lavacao.model.domain;

// Anotações JPA
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
// Cada Veículo vira uma linha da tabela
@Entity
// Nome da tabela: "veiculo"
@Table(name = "veiculo")
public class Veiculo {

    // O id é o critério de igualdade
    @EqualsAndHashCode.Include
    // Chave primária
    @Id
    // Auto incremento feito pelo banco
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Placa: obrigatória e única (não existem dois carros com a mesma placa).
    // length = 8 comporta o padrão Mercosul "ABC1D23" (7) e o antigo com hífen "ABC-1234" (8)
    @Column(nullable = false, length = 8, unique = true)
    private String placa;

    // Observações livres (ex.: "risco na porta traseira"); opcional, até 255 caracteres
    @Column(length = 255)
    private String observacoes;

    // MUITOS veículos podem ter UMA mesma cor; todo veículo precisa de uma cor
    @ManyToOne(optional = false)
    // Chave estrangeira id_cor -> cor.id
    @JoinColumn(name = "id_cor", nullable = false)
    private Cor cor;

    // MUITOS veículos podem ser de UM mesmo modelo; todo veículo precisa de um modelo
    @ManyToOne(optional = false)
    // Chave estrangeira id_modelo -> modelo.id
    @JoinColumn(name = "id_modelo", nullable = false)
    private Modelo modelo;

    // MUITOS veículos (0..*) pertencem a UM cliente (1), como mostra o diagrama.
    // O atributo se chama "proprietario" (papel no diagrama), mas aponta para a classe Cliente.
    @ManyToOne(optional = false)
    // Chave estrangeira id_cliente -> cliente.id
    @JoinColumn(name = "id_cliente", nullable = false)
    private Cliente proprietario;
}
