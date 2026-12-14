//coloquei a entidade veículo no pacote de domínio
package br.edu.ifsc.fln.lavacao.model.domain;

//importei Objects para o equals e o hashCode
import java.util.Objects;

//importei as anotações JPA do mapeamento e dos relacionamentos
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

//usei @Entity para transformar veiculo em uma tabela
@Entity
//Usei @Table para nomear a tabela como veículo
@Table(name = "veiculo")

public class Veiculo {
    //defini o id como chave primária
    @Id
    //deixei o banco gerar o id automaticamente
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    //guardei a placa do veículo
    private String placa;

    //guardei observações sobre o veículo, como riscos ou cuidados na lavação
    private String observacoes;

    //usei o @ManyToOne porque muitos veículos poem ter a mesma cor
    @ManyToOne
    //dei o nome id_cor para a chave estrangeira que aponta para a tabela cor
    @JoinColumn(name = "id_cor")
    private Cor cor;

    //usei o @ManyToOne porque muitos veículos podem ser do mesmo modelo
    @ManyToOne
    //dei o nome id_modelo para a chave estrangeira que aponta para a tabela modelo
    @JoinColumn(name = "id_modelo")
    private Modelo modelo;


    //usei o @ManyToOne porque um cliente pode ter varios veículos
    @ManyToOne
    //o atributo se chama proprietario, como no diagrama, mas a coluna aponta para a tabela cliente
    @JoinColumn(name = "id_cliente")
    private Cliente proprietario;

    //getter de id
    public Integer getId() { return id;}

    //setter de id, usado no PUT
    public void setId(Integer id) { this.id = id;}

    //getter de placa
    public String getPlaca() { return placa;}

    //setter de placa
    public void setPlaca(String placa) { this.placa = placa;}

    //getter das observações
    public String getObservacoes() { return observacoes;}

    //setter de observações
    public void setObservacoes(String observacoes) { this.observacoes = observacoes;}

    //getter da cor
    public Cor getCor() { return cor;}

    //setter da cor: no JSON eu mando "cor": {"id": 1}
    public void setCor(Cor cor) { this.cor = cor;}

    //getter do modelo
    public Modelo getModelo() { return modelo;}

    //setter do modelo. no JSON eu mando "modelo": {"id": 1}
    public void setModelo(Modelo modelo) { this.modelo = modelo;}

    //getter de proprietario
    public Cliente getProprietario() { return proprietario;}

    //setter de proprietario. no JSON eu mando "proprietario": {"id": 1}
    public void setProprietario(Cliente proprietario) { this.proprietario = proprietario;}

    //gerei o hashCode pelo id
    @Override
    public int hashCode() { return Objects.hash(id);}

    //considero dois veículos iguais quando tem o mesmo id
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
        //compara os ids dos dois veículos
        Veiculo other = (Veiculo) obj;
        return Objects.equals(id, other.id);

    }

}
