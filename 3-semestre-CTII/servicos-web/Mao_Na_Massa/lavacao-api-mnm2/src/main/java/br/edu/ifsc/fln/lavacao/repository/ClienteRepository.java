// Pacote dos repositórios
package br.edu.ifsc.fln.lavacao.repository;

// Lista de resultados
import java.util.List;

// Métodos de CRUD prontos
import org.springframework.data.jpa.repository.JpaRepository;
// Componente do Spring
import org.springframework.stereotype.Repository;

// Entidade manipulada
import br.edu.ifsc.fln.lavacao.model.domain.Cliente;

// Registra no Spring
@Repository
// Cuida da entidade Cliente, cujo id é Integer
public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

    // SELECT * FROM cliente ORDER BY nome ASC
    List<Cliente> findAllByOrderByNomeAsc();

    // Já existe cliente com este e-mail?
    boolean existsByEmailIgnoreCase(String email);

    // Já existe OUTRO cliente (id diferente) com este e-mail?
    boolean existsByEmailIgnoreCaseAndIdNot(String email, Integer id);
}
