//coloquei a entidade Cliente no pacote de domínio
package br.edu.ifsc.fln.lavacao.model.domain;

//importei o LocalDate para guardar a data de cadastro sem horário
import java.time.LocalDate;

//importei objects para o equals e o hashCode
import java.util.Objects;

//importei as anotações JPA do mapeamento
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

//usei @Entry para dizer que Cliente é uma tabela no banco
@Entity
//usei @Table para nomear a tabela como cliente
@Table(name = "cliente")

public class Cliente {
    //defini id como chave primária
    @Id
    //pedi que o banco gere o id automaticamente
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    //guardo o nome do cliente da lavação
    private String nome;

    //guardo o celular como String porque pode ter parênteses, traço e espaço
    private String celular;

    //guardo o email do cliente
    private String email;

    //guardo a data em que o cliente foi cadastrado. o Hibernate cria a coluna data_cadastro
    private LocalDate dataCadastro;

    //getter do id
    public Integer getId() { return id;}

    //setter do id
    public void setId(Integer id) { this.id = id;}

    //getter do nome
    public String getNome() { return nome;}

    //setter do nome
    public void setNome(String nome) { this.nome = nome;}

    //getter do celular
    public String getCelular() { return celular;}

    //setter de celular
    public void setCelular(String celular) { this.celular = celular;}

    //getter do email
    public String getEmail() { return email;}

    //setter do email
    public void setEmail(String email) { this.email = email;}

    //getter da data de cadastro
    public LocalDate getDataCadastro() { return dataCadastro;}

    //setter da data de cadastro, que o controller também usa para preencher a data de hoje
    public void setDataCadastro(LocalDate dataCadastro) { this.dataCadastro = dataCadastro;}

    //gero o hashCode pelo id
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    //considero dois clientes iguais quando tem o mesmo id
    @Override
    public boolean equals(Object obj) {
        //se for o mesmo objeto, é igual
        if(this == obj)
            return true;
        //se o outro for nulo, não é igual
        if(obj == null)
            return false;
        //se as classes forem diferentes, não é igual
        if(getClass() != obj.getClass())
            return false;
        //comparo os ids dos dois clientes
        Cliente other = (Cliente) obj;
        return Objects.equals(id, other.id);
    }
}
