//coloquei a interface no pacote repository
package br.edu.ifsc.fln.lavacao.repository;

//importei o JpaRepository, que já traz os métodos de crud
import org.springframework.data.jpa.repository.JpaRepository;

//importei a anotação de componente de repositório
import org.springframework.stereotype.Repository;

//importei a entidade veículo
import br.edu.ifsc.fln.lavacao.model.domain.Veiculo;

//usei @Repository para o spring gerenciar o repositório de veículos
@Repository

//herdei de JpaRepository para a entidade veiculo, que tem id do tipo Integer
public interface VeiculoRepository extends JpaRepository<Veiculo, Integer>{
    //os métodos de crud são fornecidos pelo spring data JPA
}
