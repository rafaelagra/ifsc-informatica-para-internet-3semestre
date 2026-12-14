//coloquei a entidade cor no pacote de domínio
package br.edu.ifsc.fln.lavacao.model.domain;

//importei Objects para o equals e o hashCode
import java.util.Objects;

//importei as anotações JPA que preciso para o mapeamento
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

//usei @Entity para transformar a classe cor em uma tabela do banco
@Entity
//usei @Table para nomear a tabela como cor
@Table(name = "cor")

public class Cor {
    //defini o id como chave primária
    @Id
    //deixo o banco gerar o valor do id automaticamente
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    //guardei o nome da cor, (EX: preto, branco, etc.)
    private String nome;

    //getter do id
    public Integer getId() { return id;}

    //setter do id, usado no PUT
    public void setId(Integer id) {this.id = id;}

    //getter do nome
    public String getNome() { return nome;}

    //setter de nome
    public void setNome(String nome) { this.nome = nome;}

    //gerei o hashCode a partir do id
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    //considero duas cores iguais quando elas tem o mesmo id
    @Override
    public boolean equals(Object obj) {
        //se for o mesmo objeto, é igual
        if(this == obj)
            return true;
        //se outro for nulo, não é igual
        if(obj == null)
            return false;
        //se as classes forem diferentes, não é igual
        if(getClass() != obj.getClass())
            return false;
        //comparo os ids das duas cores
        Cor other = (Cor) obj;
        return Objects.equals(id, other.id);
    }
}
