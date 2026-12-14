//coloquei a classe motor no pacote de domínio
package br.edu.ifsc.fln.lavacao.model.domain;

//importei as anotações JPA que vou usar
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

//usei @Embeddable porque, no diagrama, o motor é uma composição do modelo e não tem id próprio
//assim os atributos do motor viram colunas dentro da própria tabela modelo, e não uma tabela separada
@Embeddable

public class Motor {
    //guardei a potência do motor em cavalos, como int, que é o tipo pedido no diagrama
    private int potencia;

    //usei @Enumerated(EnumType.STRING) para gravar o nome da constante (ex: FLEX) e não a posição dela
    @Enumerated(EnumType.STRING)

    //usei @Column para deixar claro o nome da coluna na tabela modelo
    @Column(name = "tipo_combustivel")
    private ETipoCombustivel tipoCombustivel;

    //getter de potencia
    public int getPotencia() { return potencia;}

    //setter de potencia, usado quando o JSON do modelo chega na requisição
    public void setPotencia(int potencia) { this.potencia = potencia;}

    //getter do tipo de combustivel
    public ETipoCombustivel getTipoCombustivel() { return tipoCombustivel;}

    //setter do tipo de combustível
    public void setTipoCombustivel(ETipoCombustivel tipoCombustivel) { this.tipoCombustivel = tipoCombustivel;}
}
