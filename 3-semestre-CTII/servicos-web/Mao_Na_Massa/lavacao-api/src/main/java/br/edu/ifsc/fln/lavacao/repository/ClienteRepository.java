//coloquei a interface no pacote repository
package br.edu.ifsc.fln.lavacao.repository;

//importei o JpaRepository, que já traz os métodos de CRUD
import org.springframework.data.jpa.repository.JpaRepository;

//importei a anotação de componente de repositório
import org.springframework.stereotype.Repository;

//importei a entidade Cliente
import br.edu.ifsc.fln.lavacao.model.domain.Cliente;

//usei @Repository para o spring gerenciar o repositório de clientes
@Repository

//herdei de JpaRepository para a entidade cliente, que tem o id do tipo Integer
public interface ClienteRepository extends JpaRepository<Cliente, Integer>{
    //os métodos de crud são fornecidos pelo spring data JPA
}
