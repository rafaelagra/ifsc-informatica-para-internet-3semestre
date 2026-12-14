//coloquei a interface no pacote repository
package br.edu.ifsc.fln.lavacao.repository;

//importei o JpaRepository, que já traz os métodos de crud
import org.springframework.data.jpa.repository.JpaRepository;

//importei a anotação de componente de repositório
import org.springframework.stereotype.Repository;

//importei a entidade modelo
import br.edu.ifsc.fln.lavacao.model.domain.Modelo;

//usei @Repository para o spring gerenciar o repositório de modelos
@Repository

//herdei de JpaRepository para a entidade modelo, que tem id do tipo Integer
//o motor é salvo junto com o modelo, por isso não precisa de um repositório próprio
public interface ModeloRepository extends JpaRepository<Modelo, Integer> {
    //os métodos de crud são fornecidos pelo spring data JPA
}
