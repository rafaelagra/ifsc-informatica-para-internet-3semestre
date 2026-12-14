// Pacote de domínio
package br.edu.ifsc.fln.lavacao.model.domain;

// Anotações JPA
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
// Anotações Lombok
import lombok.Getter;
import lombok.Setter;

// Gera os getters
@Getter
// Gera os setters
@Setter
// @Embeddable = "peça embutível": Motor NÃO tem tabela própria nem id.
// Suas colunas são "costuradas" dentro da tabela de quem o contém (modelo).
// Isso traduz a COMPOSIÇÃO do diagrama (losango preto): o motor só existe dentro de um modelo.
// Sem @EqualsAndHashCode: um objeto embutido não tem identidade própria (não tem id).
@Embeddable
public class Motor {

    // Potência em cavalos (cv). int, como pede o diagrama
    @Column(name = "potencia")
    private int potencia;

    // EnumType.STRING grava o NOME da constante ("FLEX") e não a posição dela (2).
    // Se um dia a ordem do enum mudar, os dados antigos continuam corretos.
    @Enumerated(EnumType.STRING)
    // Nome da coluna dentro da tabela modelo
    @Column(name = "tipo_combustivel", length = 20)
    private ETipoCombustivel tipoCombustivel;
}
