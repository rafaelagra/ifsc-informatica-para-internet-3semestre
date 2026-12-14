//coloquei a entidade Modelo no pacote de domínio
package br.edu.ifsc.fln.lavacao.model.domain;

//importei Objects para o equals e o hashCode
import java.util.Objects;

//importei as anotações JPA do mapeamento e dos relacionamentos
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

//usei @Entity para transformar Modelo em uma tabela
@Entity
//usei @Table para nomear a tabela como modelo
@Table(name = "modelo")
public class Modelo {
    //defini o id como chave primária
    @Id
    //deixei o banco gerar o id automaticamente
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    //guardei a descrição do modelo (EX: gol, onix, etc.)
    private String descricao;

    //usei @ManyToOne porque muitos modelos pertencem a uma mesma marca
    @ManyToOne
    //usei @JoinColumn para dar o nome id_marca para a chave estrangeira na tabela modelo
    @JoinColumn(name = "id_marca")
    private Marca marca;

    //usei @Enumerated(EnumType.STRING) para gravar a categoria como texto (PEQUENO, MEDIO...)
    @Enumerated(EnumType.STRING)
    private ECategoria categoria;

    //usei @Embedded para embutir as colunas do motor (potencia e tipo_combustivel dentro da tabela modelo
    @Embedded
    private Motor motor;

    //getter do id
    public Integer getId() { return id;}

    //setter do id, usado no PUT
    public void setId(Integer id) { this.id = id;}

    //getter da descricao
    public String getDescricao() { return descricao;}

    //setter de descricao
    public void setDescricao(String descricao) { this.descricao = descricao;}

    //getter de marca
    public Marca getMarca() { return marca;}

    //setter marca. no JSON eu informo só o id dela (EX: "marca: {"id": 1}")
    public void setMarca(Marca marca) { this.marca = marca;}

    //getter de categoria
    public ECategoria getCategoria() { return categoria;}

    //setter categoria
    public void setCategoria(ECategoria categoria) { this.categoria = categoria;}

    //getter de motor
    public Motor getMotor() { return motor;}

    //setter de motor
    public void setMotor(Motor motor) { this.motor = motor;}

    //gerei o hashCode pelo id
    @Override
    public int hashCode() { return Objects.hash(id);}

    //considero dois modelos iguais quando tem o mesmo id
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
        //comparo os ids dos dois modelos
        Modelo other = (Modelo) obj;
        return Objects.equals(id, other.id);
    }
}
