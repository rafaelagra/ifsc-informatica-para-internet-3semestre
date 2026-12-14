//coloquei a entidade no pacote de domínio do meu projeto
package br.edu.ifsc.fln.lavacao.model.domain;

//importei a classe Objects para implementar equals e hashCode
import java.util.Objects;

//importei as anotações da jakarta persistence API que vou usar no mapeamento
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

//usei @Entity para dizer ao JpA que essa classe representa uma tabela no banco
@Entity
//usei @Table para deixar explícito que a tabela se chama marca
@Table(name = "marca")

public class Marca {
    //marquei o id como chave primária da tabela
    @Id
    //Peço para o banco gerar o id sozinho, com auto incremento (IDENTITY)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    //guardei o nome da marca (EX: Fiat, Volkswagen, etc.)
    private String nome;

    //criei o getter do id para o spring conseguir ler o valor e montar o JSON
    public Integer getId() {
        return id;
    }

    //criei o setter do id, que usei no PUT para garantir que vou atualizar o registro certo
    public void setId(Integer id) {
        this.id = id;
    }

    //criei o getter do nome
    public String getNome() {
        return nome;
    }

    //criei o setter do nome, usado quando o JSON da requisição é convertido em objeto
    public void setNome(String nome) {
        this.nome = nome;
    }

    //sobrescrevi o hashCode usando só o id
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    //sobrescrevi o equals para considerar iguais duas marcas com o mesmo id
    @Override
    public boolean equals(Object obj) {
        //se for o mesmo objeto na memória, já sei que é igual
        if(this == obj)
            return true;
        //se outro objeto for nulo, não pode ser igual
        if(obj == null)
            return false;
        //se as classes forem diferentes, também não são iguais
        if(getClass() != obj.getClass())
            return false;
        //faço o cast e comparo os ids
        Marca other = (Marca) obj;
        return Objects.equals(id, other.id);
    }
}
