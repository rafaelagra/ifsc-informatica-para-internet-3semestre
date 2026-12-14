//coloquei a interface no pacote repository
package br.edu.ifsc.fln.lavacao.repository;

//importei o JpaRepository, que ja traz os métodos de CRUD
import org.springframework.data.jpa.repository.JpaRepository;

//importei a notação de componente de repositório
import org.springframework.stereotype.Repository;

//importei a entidade cor
import br.edu.ifsc.fln.lavacao.model.domain.Cor;

//usei @Repository para o spring gerenciar o repositório de cores
@Repository
//herdei de JpaRepository para a entidade cor, que tem o id do tipo Integer

public interface CorRepository extends JpaRepository<Cor, Integer> {
    //os métodos de CRUD são fornecidos pelo spring data jpa
}
